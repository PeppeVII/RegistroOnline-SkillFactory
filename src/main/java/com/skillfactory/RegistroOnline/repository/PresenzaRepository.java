package com.skillfactory.RegistroOnline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillfactory.RegistroOnline.model.Presenza;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PresenzaRepository extends JpaRepository<Presenza, Long> {

    List<Presenza> findByStudenteMatricola(Long matricola);

    List<Presenza> findByRegistroClasse(String classe);

    // Presenze non confermate dallo studente
    List<Presenza> findByRegistroClasseAndConfermataDaStudenteFalse(String classe);

    List<Presenza> findByStudenteMatricolaAndConfermataDaStudenteFalse(Long matricola);

    // CORRETTO: cerca per registro.classe, NON registro.id
    List<Presenza> findByRegistro_ClasseAndData(String classe, LocalDate data);

    Optional<Presenza> findByStudenteMatricolaAndData(Long matricola, LocalDate data);

    Optional<Presenza> findByStudenteMatricolaAndRegistro_ClasseAndData(
            Long matricola,
            String classe,
            LocalDate data
    );
}
