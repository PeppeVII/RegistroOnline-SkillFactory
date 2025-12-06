package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.*;
import com.skillfactory.RegistroOnline.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/professore")
public class ProfessoreController {

    @Autowired
    private StudenteRepository studenteRepository;

    @Autowired
    private RegistroRepository registroRepository;

    @Autowired
    private VotoRepository votoRepository;

    @Autowired
    private PresenzaRepository presenzaRepository;

    @Autowired
    private NotaRepository notaRepository;

    @Autowired
    private CompitoRepository compitoRepository;

    @Autowired
    private ProfessoreRepository professoreRepository;
    
    @GetMapping("/home")
    public String homeProf(Model model) {

        Professore p = professoreRepository.findById(1L) // <-- metti l’id reale
                .orElseThrow(() -> new RuntimeException("Professore non trovato"));

        List<Registro> registri = p.getRegistri();

        model.addAttribute("professore", p);
        model.addAttribute("registri", registri);

        return "professore/home";
    }


    /** ----------------------- 1. LISTA STUDENTI ----------------------- **/
    @GetMapping("/studenti")
    public String listaStudenti(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String ricerca
    ) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by("cognome").ascending());
        Page<Studente> studenti;

        if (!ricerca.isEmpty()) {
            Long matricola = null;
            try {
                matricola = Long.parseLong(ricerca);
            } catch (NumberFormatException ignored) {}
            studenti = studenteRepository
                    .findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCaseOrMatricola(
                            ricerca, ricerca, matricola, pageable);
        } else {
            studenti = studenteRepository.findAll(pageable);
        }

        model.addAttribute("studenti", studenti);
        model.addAttribute("paginaCorrente", page);
        model.addAttribute("ricerca", ricerca);
        return "professore/lista_studenti";
    }

    /** ----------------------- 2. GESTIONE STUDENTI ----------------------- **/
 /// LISTA STUDENTI
    @GetMapping("/gestione-studenti")
    public String listaStudenti(Model model) {
        model.addAttribute("studenti", studenteRepository.findAll());
        return "professore/gestione-studenti";
    }

    // FORM NUOVO STUDENTE
    @GetMapping("/gestione-studenti/nuovo")
    public String nuovoStudenteForm(Model model) {
        model.addAttribute("studente", new Studente());
        model.addAttribute("registri", registroRepository.findAll());
        return "professore/studente_form";
    }

    // SALVA NUOVO STUDENTE
    @PostMapping("/gestione-studenti/nuovo")
    public String salvaNuovoStudente(
            @ModelAttribute Studente studente,
            @RequestParam String registroId
    ) {
        Registro registro = registroRepository.findById(registroId).orElse(null);
        studente.setRegistro(registro);

        studenteRepository.save(studente);
        return "redirect:/professore/gestione-studenti";
    }

    // FORM MODIFICA STUDENTE
    @GetMapping("/gestione-studenti/modifica/{id}")
    public String modificaStudenteForm(@PathVariable Long id, Model model) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            model.addAttribute("studente", studenteOpt.get());
            model.addAttribute("registri", registroRepository.findAll());
            return "professore/studente_form";
        }
        return "redirect:/professore/gestione-studenti";
    }

    // SALVA MODIFICA STUDENTE
    @PostMapping("/gestione-studenti/modifica/{id}")
    public String salvaStudenteModificato(
            @PathVariable Long id,
            @ModelAttribute Studente studente,
            @RequestParam String registroId
    ) {
        Registro registro = registroRepository.findById(registroId).orElse(null);
        studente.setRegistro(registro);

        studente.setMatricola(id);
        studenteRepository.save(studente);

        return "redirect:/professore/gestione-studenti";
    }
    
    // CANCELLA STUDENTE
    @GetMapping("/gestione-studenti/cancella/{id}")
    public String cancellaStudente(@PathVariable Long id) {
        studenteRepository.deleteById(id);
        return "redirect:/professore/gestione-studenti";
    }



    /** ----------------------- 3. VOTI ----------------------- **/
    @GetMapping("/studenti/{id}/voti")
    public String listaVotiStudente(@PathVariable Long id, Model model) {

        Studente studente = studenteRepository.findById(id).orElse(null);
        if (studente == null) return "redirect:/professore/studenti";

        Professore professore = studente.getRegistro().getProfessori().get(0);

        model.addAttribute("studente", studente);
        model.addAttribute("voti", votoRepository.findByStudenteMatricola(id));
        model.addAttribute("professore", professore);

        return "professore/voti_studente";
    }
    
    @GetMapping("/voti/studenti")
    public String listaStudentiPerVoti(Model model,
                                       @RequestParam(defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("cognome"));
        Page<Studente> studenti = studenteRepository.findAll(pageable);

        model.addAttribute("studenti", studenti);
        model.addAttribute("paginaCorrente", page);

        return "professore/lista_studenti_voti";
    }
    
    @GetMapping("/studenti/{id}/voti/nuovo")
    public String nuovoVoto(@PathVariable Long id, Model model) {

        Studente studente = studenteRepository.findById(id).orElse(null);
        if (studente == null) return "redirect:/professore/studenti";

        Professore professore = studente.getRegistro().getProfessori().get(0);

        model.addAttribute("studente", studente);
        model.addAttribute("professore", professore);

        return "professore/voti_studente_nuovo";
    }



    @PostMapping("/studenti/{id}/voti/nuovo")
    public String inserisciVoto(@PathVariable Long id,
                                @RequestParam int valore,
                                @RequestParam Long professoreId) {

        Studente studente = studenteRepository.findById(id).orElse(null);
        Professore professore = professoreRepository.findById(professoreId).orElse(null);

        if (studente != null && professore != null) {

            Registro registro = studente.getRegistro(); // lo otteniamo direttamente

            Voto voto = new Voto();
            voto.setStudente(studente);
            voto.setProfessore(professore);
            voto.setRegistro(registro);
            voto.setValore(valore);
            voto.setData(LocalDate.now());

            votoRepository.save(voto);
        }

        return "redirect:/professore/studenti/" + id + "/voti";
    }


    @PostMapping("/studenti/{id}/voti/modifica/{votoId}")
    public String modificaVoto(@PathVariable Long id, @PathVariable Long votoId, @RequestParam int valore) {
        votoRepository.findById(votoId).ifPresent(v -> {
            v.setValore(valore);
            votoRepository.save(v);
        });
        return "redirect:/professore/studenti/" + id + "/voti";
    }

    @GetMapping("/studenti/{id}/voti/cancella/{votoId}")
    public String cancellaVoto(@PathVariable Long id, @PathVariable Long votoId) {
        votoRepository.deleteById(votoId);
        return "redirect:/professore/studenti/" + id + "/voti";
    }

    /** ----------------------- 4. PRESENZE ----------------------- **/
    @GetMapping("/studenti/{id}/presenze")
    public String listaPresenzeStudente(@PathVariable Long id, Model model) {
        studenteRepository.findById(id).ifPresent(studente -> {
            model.addAttribute("studente", studente);
            model.addAttribute("presenze", presenzaRepository.findByStudenteMatricola(id));
        });
        return "professore/presenze_studente";
    }

    @PostMapping("/studenti/{id}/presenze/nuova")
    public String inserisciPresenza(@PathVariable Long id, @RequestParam boolean presente,
                                    @RequestParam String classe) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        Optional<Registro> registroOpt = registroRepository.findById(classe);

        if (studenteOpt.isPresent() && registroOpt.isPresent()) {
            Presenza p = new Presenza();
            p.setStudente(studenteOpt.get());
            p.setRegistro(registroOpt.get());
            p.setPresente(presente);
            p.setData(LocalDate.now());
            p.setConfermataDaStudente(false);
            presenzaRepository.save(p);
        }
        return "redirect:/professore/studenti/" + id + "/presenze";
    }

    @PostMapping("/studenti/{id}/presenze/modifica/{presenzaId}")
    public String modificaPresenza(@PathVariable Long id, @PathVariable Long presenzaId,
                                   @RequestParam boolean presente) {
        presenzaRepository.findById(presenzaId).ifPresent(p -> {
            p.setPresente(presente);
            p.setConfermataDaStudente(false);
            presenzaRepository.save(p);
        });
        return "redirect:/professore/studenti/" + id + "/presenze";
    }

    /** ----------------------- 5. NOTE ----------------------- **/
    @GetMapping("/studenti/{matricola}/note")
    public String listaNoteStudente(@PathVariable Long matricola, Model model) {
        studenteRepository.findById(matricola).ifPresent(studente -> {
            model.addAttribute("studente", studente);
            // QUI usiamo davvero la matricola dello studente, non l'id
            model.addAttribute("note",
                    notaRepository.findByStudente_Matricola(studente.getMatricola()));
            Professore professore = studente.getRegistro().getProfessori().get(0);
            model.addAttribute("professore", professore);

        });
        return "professore/note_studente";
    }
    
    @GetMapping("/studenti/{matricola}/note/nuova")
    public String mostraFormNuovaNota(@PathVariable Long matricola, Model model) {

        Studente studente = studenteRepository.findById(matricola).orElse(null);
        if (studente == null) return "redirect:/professore/studenti";

        // Prendiamo il primo professore associato al registro
        Professore professore = studente.getRegistro().getProfessori().get(0);

        model.addAttribute("studente", studente);
        model.addAttribute("professore", professore);

        return "professore/note_studente_nuova";
    }



    @PostMapping("/studenti/{id}/note/nuova")
    public String inserisciNota(@PathVariable Long id,
                                @RequestParam String contenuto,
                                @RequestParam Long professoreId,
                                RedirectAttributes redirectAttributes) {

        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        Optional<Professore> profOpt = professoreRepository.findById(professoreId);

        if (studenteOpt.isPresent() && profOpt.isPresent()) {
            Studente studente = studenteOpt.get();
            Professore professore = profOpt.get();

            Nota nota = new Nota();
            nota.setStudente(studente);
            nota.setProfessore(professore);       // collega la nota al prof
            nota.setRegistro(studente.getRegistro()); // se in Nota hai il campo Registro (ce l’hai)
            nota.setContenuto(contenuto);
            nota.setDaStudente(false);           // è una nota del professore

            notaRepository.save(nota);
            
            redirectAttributes.addFlashAttribute("successo", "Nota aggiunta correttamente.");
        }
        return "redirect:/professore/studenti/" + id + "/note";
    }


    @GetMapping("/studenti/{id}/note/cancella/{notaId}")
    public String cancellaNota(@PathVariable Long id, @PathVariable Long notaId, RedirectAttributes redirectAttributes) {
        notaRepository.deleteById(notaId);
        
        redirectAttributes.addFlashAttribute("eliminata", "Nota eliminata.");

        return "redirect:/professore/studenti/" + id + "/note";
    }



    /** ----------------------- 6. COMPITI ----------------------- **/
    @GetMapping("/compiti")
    public String listaCompiti(Model model) {
        model.addAttribute("compiti", compitoRepository.findAll());
        return "professore/compiti";
    }

    @GetMapping("/compiti/nuovo")
    public String nuovoCompitoForm(Model model) {
        model.addAttribute("compito", new Compito());
        model.addAttribute("registri", registroRepository.findAll());
        model.addAttribute("professori", professoreRepository.findAll());
        return "professore/compito_form";
    }

    @PostMapping("/compiti/nuovo")
    public String salvaNuovoCompito(@ModelAttribute Compito compito,
                                    @RequestParam String registroClasse,
                                    @RequestParam Long professoreId) {

        Registro registro = registroRepository.findById(registroClasse).orElse(null);
        Professore prof = professoreRepository.findById(professoreId).orElse(null);

        if (registro != null && prof != null) {
            compito.setRegistro(registro);
            compito.setProfessore(prof);
            compitoRepository.save(compito);
        }

        return "redirect:/professore/compiti";
    }

    @GetMapping("/compiti/modifica/{id}")
    public String modificaCompitoForm(@PathVariable Long id, Model model) {

        Compito compito = compitoRepository.findById(id).orElse(null);
        if (compito == null) return "redirect:/professore/compiti";

        model.addAttribute("compito", compito);
        model.addAttribute("registri", registroRepository.findAll());
        model.addAttribute("professori", professoreRepository.findAll());

        return "professore/compito_form";
    }

    @PostMapping("/compiti/modifica/{id}")
    public String salvaModificaCompito(@PathVariable Long id,
                                       @ModelAttribute Compito compito,
                                       @RequestParam String registroClasse,
                                       @RequestParam Long professoreId) {

        Registro registro = registroRepository.findById(registroClasse).orElse(null);
        Professore prof = professoreRepository.findById(professoreId).orElse(null);

        compito.setId(id);
        compito.setRegistro(registro);
        compito.setProfessore(prof);

        compitoRepository.save(compito);

        return "redirect:/professore/compiti";
    }

    @GetMapping("/compiti/cancella/{id}")
    public String cancellaCompito(@PathVariable Long id) {
        compitoRepository.deleteById(id);
        return "redirect:/professore/compiti";
    }

    
 // ----------------- REGISTRO DI CLASSE (PROF) -----------------
    @GetMapping("/registro/{classe}")
    public String registroClasse(@PathVariable String classe,
                                 @RequestParam(defaultValue = "0") int page,
                                 Model model) {

        // 1. Recupero il registro (classe)
        Optional<Registro> registroOpt = registroRepository.findById(classe);
        if (registroOpt.isEmpty()) {
            // se qualcosa va storto torno alla home del prof
            return "redirect:/professore/home";
        }
        Registro registro = registroOpt.get();

        // 2. Paginazione: 5 studenti per pagina
        Pageable pageable = PageRequest.of(page, 5, Sort.by("cognome").ascending());
        Page<Studente> studentiPage = studenteRepository.findByRegistro(registro, pageable);

        // 3. Data di oggi
        LocalDate dataOggi = LocalDate.now();

        // 4. Presenze già inserite per oggi
        //   (per quella classe e per quella data)
        List<Presenza> presenzeOggi =
                presenzaRepository.findByRegistro_ClasseAndData(classe, dataOggi);

        // 5. Creo una mappa <matricolaStudente, presente?>
        Map<Long, Boolean> presenzeMap = new HashMap<>();
        for (Presenza p : presenzeOggi) {
            if (p.getStudente() != null && p.getStudente().getMatricola() != null) {
                presenzeMap.put(p.getStudente().getMatricola(), p.isPresente());
            }
        }

        // 6. Attributi per la view
        model.addAttribute("registro", registro);
        model.addAttribute("dataOggi", dataOggi);
        model.addAttribute("studentiPage", studentiPage);
        model.addAttribute("presenzeMap", presenzeMap);
        model.addAttribute("paginaCorrente", page);
        model.addAttribute("totalePagine", studentiPage.getTotalPages());

        return "professore/registro_classe";
    }

    @PostMapping("/registro/{classe}")
    public String salvaPresenzeClasse(@PathVariable String classe,
                                      @RequestParam Map<String, String> formParams,
                                      @RequestParam(defaultValue = "0") int page) {

        Optional<Registro> registroOpt = registroRepository.findById(classe);
        if (registroOpt.isEmpty()) {
            return "redirect:/professore/home";
        }
        Registro registro = registroOpt.get();

        // stessa paginazione usata nel GET
        Pageable pageable = PageRequest.of(page, 5, Sort.by("cognome").ascending());
        Page<Studente> studentiPage = studenteRepository.findByRegistro(registro, pageable);

        LocalDate dataOggi = LocalDate.now();

        for (Studente studente : studentiPage.getContent()) {
            String key = "presente_" + studente.getMatricola();
            boolean presente = formParams.containsKey(key); // checkbox = presente se arriva

            // cerco se esiste già una presenza per quello studente, quella classe e quella data
            Optional<Presenza> presenzaOpt =
                    presenzaRepository.findByStudenteMatricolaAndRegistro_ClasseAndData(
                            studente.getMatricola(),
                            classe,
                            dataOggi
                    );

            Presenza presenza;
            if (presenzaOpt.isPresent()) {
                presenza = presenzaOpt.get();
            } else {
                presenza = new Presenza();
                presenza.setStudente(studente);
                presenza.setRegistro(registro);
                presenza.setData(dataOggi);
            }

            // qui soddisfiamo la tua richiesta:
            // "la presenza una volta salvata si deve dare la possibilità al prof di toglierla"
            // usiamo semplicemente il boolean "presente"
            presenza.setPresente(presente);

            // ogni volta che il prof cambia la presenza,
            // lo studente dovrà riconfermare
            presenza.setConfermataDaStudente(false);

            presenzaRepository.save(presenza);
        }

        // dopo il salvataggio restiamo sulla stessa pagina
        return "redirect:/professore/registro/" + classe + "?page=" + page;
    }


}

