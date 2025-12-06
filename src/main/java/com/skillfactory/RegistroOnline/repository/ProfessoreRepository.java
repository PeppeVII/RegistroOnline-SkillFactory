package com.skillfactory.RegistroOnline.repository;

import com.skillfactory.RegistroOnline.model.Professore;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfessoreRepository extends JpaRepository<Professore, Long> {

	List<Professore> findByMateriaContainingIgnoreCase(String materia);

    // Paginazione per la lista professori
    Page<Professore> findAll(Pageable pageable);

    // Ricerca combinata: nome, cognome, materia
    Page<Professore> findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCaseOrMateriaContainingIgnoreCase(
            String nome, String cognome, String materia, Pageable pageable);
}