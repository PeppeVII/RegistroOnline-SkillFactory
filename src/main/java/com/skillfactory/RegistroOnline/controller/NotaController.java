package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.*;
import com.skillfactory.RegistroOnline.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/note")
public class NotaController {

    @Autowired
    private NotaRepository notaRepository;

    @Autowired
    private StudenteRepository studenteRepository;

    @Autowired
    private ProfessoreRepository professoreRepository;

    /** LISTA NOTE DELLO STUDENTE **/
    @GetMapping("/studente/{matricola}")
    public String listaNoteStudente(@PathVariable Long matricola, Model model) {
        Optional<Studente> studOpt = studenteRepository.findById(matricola);

        if (studOpt.isPresent()) {
            model.addAttribute("studente", studOpt.get());
            model.addAttribute("note", notaRepository.findByStudente_Matricola(matricola));
            return "note/lista_note";
        }
        return "redirect:/professore/studenti";
    }

    /** INSERISCI NOTA **/
    @PostMapping("/studente/{matricola}/nuova")
    public String salvaNota(
            @PathVariable Long matricola,
            @RequestParam String contenuto,
            @RequestParam Long professoreId
    ) {
        Optional<Studente> studOpt = studenteRepository.findById(matricola);
        Optional<Professore> profOpt = professoreRepository.findById(professoreId);

        if (studOpt.isPresent() && profOpt.isPresent()) {
            Nota n = new Nota();
            n.setStudente(studOpt.get());
            n.setProfessore(profOpt.get());
            n.setContenuto(contenuto);
            notaRepository.save(n);
        }
        return "redirect:/note/studente/" + matricola;
    }

    /** CANCELLA NOTA **/
    @GetMapping("/cancella/{id}")
    public String cancellaNota(@PathVariable Long id) {
        Optional<Nota> notaOpt = notaRepository.findById(id);
        if (notaOpt.isPresent()) {
            Long matricola = notaOpt.get().getStudente().getMatricola();
            notaRepository.deleteById(id);
            return "redirect:/note/studente/" + matricola;
        }
        return "redirect:/professore/studenti";
    }
}


