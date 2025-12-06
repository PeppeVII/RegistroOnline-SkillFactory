package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.*;
import com.skillfactory.RegistroOnline.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/studente")
public class StudenteController {

    @Autowired
    private StudenteRepository studenteRepository;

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
    
    
    @GetMapping("")
    public String redirectStudente() {
        return "redirect:/studente/1/home"; // oppure /home se faremo la home dello studente
    }

    
    /** ----------------------- 0. DASHBOARD STUDENTE ----------------------- **/
    @GetMapping("/{id}/home")
    public String homeStudente(@PathVariable Long id, Model model) {

        Studente studente = studenteRepository.findById(id).orElse(null);
        if (studente == null) return "redirect:/";

        // piccoli riepiloghi (senza fare metodi extra nel repository)
        int numeroVoti = votoRepository.findByStudente(studente).size();
        int numeroCompiti = compitoRepository
                .findByRegistroClasse(studente.getRegistro().getClasse())
                .size();
        int numeroNote = notaRepository.findByStudente(studente).size();
        int numeroPresenze = presenzaRepository.findByStudenteMatricola(id).size();

        model.addAttribute("studente", studente);
        model.addAttribute("numeroVoti", numeroVoti);
        model.addAttribute("numeroCompiti", numeroCompiti);
        model.addAttribute("numeroNote", numeroNote);
        model.addAttribute("numeroPresenze", numeroPresenze);

        return "studente/home";
    }


    /** ----------------------- 1. VISUALIZZAZIONE VOTI ----------------------- **/
    @GetMapping("/{id}/voti")
    public String listaVoti(@PathVariable Long id,
                            @RequestParam(defaultValue = "") String ricerca,
                            Model model) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            Studente studente = studenteOpt.get();
            List<Voto> voti = votoRepository.findByStudente(studente);
            if (!ricerca.isEmpty()) {
                voti = voti.stream()
                        .filter(v -> v.getProfessore().getMateria().toLowerCase()
                                .contains(ricerca.toLowerCase()))
                        .toList();
            }
            model.addAttribute("studente", studente);
            model.addAttribute("voti", voti);
            model.addAttribute("ricerca", ricerca);
            return "studente/voti";
        }
        return "redirect:/studente/lista";
    }

    /** ----------------------- 2. VISUALIZZAZIONE COMPITI ----------------------- **/
    @GetMapping("/{id}/compiti")
    public String listaCompiti(@PathVariable Long id,
                               @RequestParam(defaultValue = "") String ricerca,
                               Model model) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            Studente studente = studenteOpt.get();
            List<Compito> compiti =
                    compitoRepository.findByRegistroClasse(studente.getRegistro().getClasse());
            if (!ricerca.isEmpty()) {
                compiti = compiti.stream()
                        .filter(c -> c.getProfessore().getMateria().toLowerCase()
                                .contains(ricerca.toLowerCase()))
                        .toList();
            }
            model.addAttribute("studente", studente);
            model.addAttribute("compiti", compiti);
            model.addAttribute("ricerca", ricerca);
            return "studente/compiti";
        }
        return "redirect:/studente/lista";
    }

    /** ----------------------- 3. VISUALIZZAZIONE NOTE ----------------------- **/
    @GetMapping("/{id}/note")
    public String listaNote(@PathVariable Long id,
                            @RequestParam(defaultValue = "") String ricerca,
                            Model model) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            Studente studente = studenteOpt.get();
            List<Nota> note = notaRepository.findByStudente(studente)
                    .stream()
                    .filter(n -> !n.isDaStudente()) // solo note dei prof
                    .toList();
            if (!ricerca.isEmpty()) {
                note = note.stream()
                        .filter(n -> n.getContenuto().toLowerCase()
                                .contains(ricerca.toLowerCase()))
                        .toList();
            }
            model.addAttribute("studente", studente);
            model.addAttribute("note", note);
            model.addAttribute("ricerca", ricerca);
            return "studente/note";
        }
        return "redirect:/studente/lista";
    }

    /** ----------------------- 4. INSERIMENTO NOTE STUDENTE ----------------------- **/
    @PostMapping("/{id}/note/nuova")
    public String inserisciNotaStudente(@PathVariable Long id,
                                        @RequestParam String contenuto) {
        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            Nota nota = new Nota();
            nota.setStudente(studenteOpt.get());
            nota.setContenuto(contenuto);
            nota.setDaStudente(true); // nota scritta dallo studente
            notaRepository.save(nota);
        }
        return "redirect:/studente/" + id + "/note";
    }

    /** ----------------------- 5. PRESENZE ----------------------- **/
    @GetMapping("/{id}/presenze")
    public String listaPresenze(@PathVariable Long id,
                                Model model,
                                @ModelAttribute("errore") String errore) {

        Optional<Studente> studenteOpt = studenteRepository.findById(id);
        if (studenteOpt.isPresent()) {
            Studente studente = studenteOpt.get();
            List<Presenza> presenze = presenzaRepository.findByStudenteMatricola(id);

            model.addAttribute("studente", studente);
            model.addAttribute("presenze", presenze);

            // se esiste un messaggio di errore passato via redirect, lo mostriamo
            if (errore != null && !errore.isBlank()) {
                model.addAttribute("errore", errore);
            }

            return "studente/presenze";
        }
        return "redirect:/studente/lista";
    }

    @PostMapping("/{id}/presenze/conferma/{presenzaId}")
    public String confermaPresenza(@PathVariable Long id,
                                   @PathVariable Long presenzaId,
                                   @RequestParam boolean confermata,
                                   RedirectAttributes redirectAttributes) {

        Optional<Presenza> presenzaOpt = presenzaRepository.findById(presenzaId);

        if (presenzaOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Errore, parlane con il professore"
            );
            return "redirect:/studente/" + id + "/presenze";
        }

        Presenza p = presenzaOpt.get();
        p.setConfermataDaStudente(confermata);

        // Se lo studente non conferma coerentemente con quanto segnato dal prof
        if (p.isPresente() != confermata) {
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Errore, parlane con il professore"
            );
        }

        presenzaRepository.save(p);

        return "redirect:/studente/" + id + "/presenze";
    }

    /** ----------------------- 6. LISTA PROFESSORI ----------------------- **/
    @GetMapping("/{id}/professori")
    public String listaProfessori(@PathVariable Long id,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "") String ricerca,
                                  Model model) {

        Studente studente = studenteRepository.findById(id).orElse(null);
        if (studente == null) return "redirect:/studente";

        Pageable pageable = PageRequest.of(page, 5, Sort.by("cognome").ascending());
        Page<Professore> professori;

        if (!ricerca.isEmpty()) {
            professori = professoreRepository
                    .findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCaseOrMateriaContainingIgnoreCase(
                            ricerca, ricerca, ricerca, pageable);
        } else {
            professori = professoreRepository.findAll(pageable);
        }

        model.addAttribute("studente", studente);  // ⭐ NECESSARIO ⭐
        model.addAttribute("professori", professori);
        model.addAttribute("paginaCorrente", page);
        model.addAttribute("ricerca", ricerca);

        return "studente/professori";
    }

}


