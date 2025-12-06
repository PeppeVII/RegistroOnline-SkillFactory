package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.*;
import com.skillfactory.RegistroOnline.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/voti")
public class VotoController {

    @Autowired
    private VotoRepository votoRepository;

    @Autowired
    private StudenteRepository studenteRepository;

    @Autowired
    private RegistroRepository registroRepository;

    @Autowired
    private ProfessoreRepository professoreRepository;

    /** LISTA VOTI PER STUDENTE **/
    @GetMapping("/studente/{matricola}")
    public String listaVoti(@PathVariable Long matricola, Model model) {
        Optional<Studente> studOpt = studenteRepository.findById(matricola);

        if (studOpt.isPresent()) {
            model.addAttribute("studente", studOpt.get());
            model.addAttribute("voti", votoRepository.findByStudente(studOpt.get()));
            return "voti/lista_voti";
        }
        return "redirect:/professore/studenti";
    }

    /** INSERISCI VOTO **/
    @PostMapping("/studente/{matricola}/nuovo")
    public String inserisciVoto(
            @PathVariable Long matricola,
            @RequestParam int valore,
            @RequestParam String classe,
            @RequestParam Long professoreId
    ) {
        Optional<Studente> studOpt = studenteRepository.findById(matricola);
        Optional<Professore> profOpt = professoreRepository.findById(professoreId);
        Optional<Registro> regOpt = registroRepository.findById(classe);

        if (studOpt.isPresent() && profOpt.isPresent() && regOpt.isPresent()) {
            Voto v = new Voto();
            v.setValore(valore);
            v.setData(LocalDate.now());
            v.setStudente(studOpt.get());
            v.setProfessore(profOpt.get());
            v.setRegistro(regOpt.get());

            votoRepository.save(v);
        }
        return "redirect:/voti/studente/" + matricola;
    }

    /** MODIFICA VOTO **/
    @PostMapping("/modifica/{id}")
    public String modificaVoto(
            @PathVariable Long id,
            @RequestParam int valore
    ) {
        Optional<Voto> votoOpt = votoRepository.findById(id);
        if (votoOpt.isPresent()) {
            Voto v = votoOpt.get();
            v.setValore(valore);
            votoRepository.save(v);

            return "redirect:/voti/studente/" + v.getStudente().getMatricola();
        }
        return "redirect:/professore/studenti";
    }

    /** CANCELLA VOTO **/
    @GetMapping("/cancella/{id}")
    public String cancellaVoto(@PathVariable Long id) {
        Optional<Voto> votoOpt = votoRepository.findById(id);
        if (votoOpt.isPresent()) {
            Long matricola = votoOpt.get().getStudente().getMatricola();
            votoRepository.deleteById(id);
            return "redirect:/voti/studente/" + matricola;
        }
        return "redirect:/professore/studenti";
    }
}
