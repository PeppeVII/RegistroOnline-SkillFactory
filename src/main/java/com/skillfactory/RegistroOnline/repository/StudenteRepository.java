package com.skillfactory.RegistroOnline.repository;

import com.skillfactory.RegistroOnline.model.Registro;
import com.skillfactory.RegistroOnline.model.Studente;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudenteRepository extends JpaRepository<Studente, Long> {

    List<Studente> findByRegistro(Registro registro);

    Page<Studente> findByRegistro(Registro registro, Pageable pageable);

    Page<Studente> findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCaseOrMatricola(
            String nome, String cognome, Long matricola, Pageable pageable);
    
    Page<Studente> findByRegistro_Classe(String classe, Pageable pageable);

    List<Studente> findByCognomeContainingIgnoreCase(String cognome);

    List<Studente> findByNomeContainingIgnoreCase(String nome);

    List<Studente> findByMatricola(Long matricola);

    // CORRETTO: cerca per registro.classe
    List<Studente> findByRegistro_Classe(String classe);
}
