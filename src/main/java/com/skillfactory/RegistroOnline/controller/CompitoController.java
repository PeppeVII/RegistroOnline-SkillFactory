package com.skillfactory.RegistroOnline.controller;

import com.skillfactory.RegistroOnline.model.*;
import com.skillfactory.RegistroOnline.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/compiti")
public class CompitoController {

    @Autowired
    private CompitoRepository compitoRepository;

    @Autowired
    private RegistroRepository registroRepository;

    @Autowired
    private ProfessoreRepository professoreRepository;

    /** LISTA COMPITI PER CLASSE **/
    @GetMapping("/{classe}")
    public String listaCompitiPerClasse(@PathVariable String classe, Model model) {
        model.addAttribute("classe", classe);
        model.addAttribute("compiti", compitoRepository.findByRegistroClasse(classe));
        return "compiti/lista_compiti";
    }

    /** FORM NUOVO COMPITO **/
    @GetMapping("/nuovo/{classe}")
    public String nuovoCompitoForm(@PathVariable String classe, Model model) {
        model.addAttribute("classe", classe);
        model.addAttribute("professori", professoreRepository.findAll());
        return "compiti/compito_form";
    }

    /** SALVA COMPITO **/
    @PostMapping("/nuovo/{classe}")
    public String salvaCompito(
            @PathVariable String classe,
            @RequestParam String descrizione,
            @RequestParam Long professoreId,
            @RequestParam String dataConsegna
    ) {
        Optional<Registro> registroOpt = registroRepository.findById(classe);
        Optional<Professore> profOpt = professoreRepository.findById(professoreId);

        if (registroOpt.isPresent() && profOpt.isPresent()) {
            Compito c = new Compito();
            c.setDescrizione(descrizione);
            c.setRegistro(registroOpt.get());
            c.setProfessore(profOpt.get());
            c.setDataConsegna(LocalDate.parse(dataConsegna));

            compitoRepository.save(c);
        }
        return "redirect:/compiti/" + classe;
    }

    /** MODIFICA COMPITO **/
    @GetMapping("/modifica/{id}")
    public String modificaCompitoForm(@PathVariable Long id, Model model) {
        Optional<Compito> compitoOpt = compitoRepository.findById(id);
        if (compitoOpt.isPresent()) {
            model.addAttribute("compito", compitoOpt.get());
            model.addAttribute("professori", professoreRepository.findAll());
            return "compiti/modifica_compito";
        }
        return "redirect:/compiti";
    }

    @PostMapping("/modifica/{id}")
    public String salvaCompitoModificato(
            @PathVariable Long id,
            @RequestParam String descrizione,
            @RequestParam String dataConsegna
    ) {
        Optional<Compito> compitoOpt = compitoRepository.findById(id);
        if (compitoOpt.isPresent()) {
            Compito c = compitoOpt.get();
            c.setDescrizione(descrizione);
            c.setDataConsegna(LocalDate.parse(dataConsegna));
            compitoRepository.save(c);

            return "redirect:/compiti/" + c.getRegistro().getClasse();
        }
        return "redirect:/compiti";
    }

    /** CANCELLA COMPITO **/
    @GetMapping("/cancella/{id}")
    public String cancellaCompito(@PathVariable Long id) {
        Optional<Compito> compitoOpt = compitoRepository.findById(id);
        if (compitoOpt.isPresent()) {
            String classe = compitoOpt.get().getRegistro().getClasse();
            compitoRepository.deleteById(id);
            return "redirect:/compiti/" + classe;
        }
        return "redirect:/compiti";
    }
}
