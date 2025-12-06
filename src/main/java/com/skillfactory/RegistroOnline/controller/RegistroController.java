package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.Registro;
import com.skillfactory.RegistroOnline.model.Studente;
import com.skillfactory.RegistroOnline.model.Compito;
import com.skillfactory.RegistroOnline.model.Presenza;

import com.skillfactory.RegistroOnline.repository.RegistroRepository;
import com.skillfactory.RegistroOnline.repository.StudenteRepository;
import com.skillfactory.RegistroOnline.repository.CompitoRepository;
import com.skillfactory.RegistroOnline.repository.PresenzaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    @Autowired
    private RegistroRepository registroRepository;

    @Autowired
    private StudenteRepository studenteRepository;

    @Autowired
    private CompitoRepository compitoRepository;

    @Autowired
    private PresenzaRepository presenzaRepository;

    // ------------------------------------------
    // LISTA REGISTRI
    // ------------------------------------------
    @GetMapping("/lista")
    public String listaRegistri(Model model) {
        List<Registro> registri = registroRepository.findAll();
        model.addAttribute("registri", registri);
        return "registro/lista";
    }

    // ------------------------------------------
    // CREA REGISTRO
    // ------------------------------------------
    @GetMapping("/nuovo")
    public String nuovoRegistro(Model model) {
        model.addAttribute("registro", new Registro());
        return "registro/form";
    }

    @PostMapping("/salva")
    public String salvaRegistro(@ModelAttribute Registro registro) {
        registroRepository.save(registro);
        return "redirect:/registro/lista";
    }

    // ------------------------------------------
    // MODIFICA REGISTRO
    // ------------------------------------------
    @GetMapping("/modifica/{classe}")
    public String modificaRegistro(@PathVariable String classe, Model model) {
        Optional<Registro> registroOpt = registroRepository.findById(classe);

        if (registroOpt.isPresent()) {
            model.addAttribute("registro", registroOpt.get());
            return "registro/form";
        }

        return "redirect:/registro/lista";
    }

    // ------------------------------------------
    // ELIMINA REGISTRO
    // ------------------------------------------
    @GetMapping("/elimina/{id}")
    public String eliminaRegistro(@PathVariable String classe) {
        registroRepository.deleteById(classe);
        return "redirect:/registro/lista";
    }

    // ------------------------------------------
    // VISUALIZZA STUDENTI DI UNA CLASSE
    // ------------------------------------------
    @GetMapping("/{id}/studenti")
    public String studentiDellaClasse(@PathVariable String classe, Model model) {

        Optional<Registro> registroOpt = registroRepository.findById(classe);
        if (registroOpt.isEmpty()) {
            return "redirect:/registro/lista";
        }

        Registro registro = registroOpt.get();

        // usa il tuo metodo esistente
        List<Studente> studenti = studenteRepository.findByRegistro(registro);

        model.addAttribute("registro", registro);
        model.addAttribute("studenti", studenti);

        return "registro/studenti";
    }

    // ------------------------------------------
    // VISUALIZZA COMPITI DELLA CLASSE
    // ------------------------------------------
    @GetMapping("/{id}/compiti")
    public String compitiDellaClasse(@PathVariable String classe, Model model) {

        Optional<Registro> registroOpt = registroRepository.findById(classe);
        if (registroOpt.isEmpty()) {
            return "redirect:/registro/lista";
        }

        Registro registro = registroOpt.get();

        // usa il metodo già presente: findByRegistro()
        List<Compito> compiti = compitoRepository.findByRegistro(registro);

        model.addAttribute("registro", registro);
        model.addAttribute("compiti", compiti);

        return "registro/compiti";
    }

    // ------------------------------------------
    // VISUALIZZA PRESENZE DELLA CLASSE
    // ------------------------------------------
    @GetMapping("/{id}/presenze")
    public String presenzeDellaClasse(@PathVariable String classe, Model model) {

        Optional<Registro> registroOpt = registroRepository.findById(classe);
        if (registroOpt.isEmpty()) {
            return "redirect:/registro/lista";
        }

        Registro registro = registroOpt.get();

        // il repository usa la classe come stringa
        List<Presenza> presenze = presenzaRepository.findByRegistroClasse(registro.getClasse());

        model.addAttribute("registro", registro);
        model.addAttribute("presenze", presenze);

        return "registro/presenze";
    }

}

