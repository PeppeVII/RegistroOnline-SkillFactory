package com.skillfactory.RegistroOnline.repository;

import java.util.List;

import com.skillfactory.RegistroOnline.model.*;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface NotaRepository extends JpaRepository<Nota, Long>{
	
	List<Nota> findByStudente(Studente studente);

    List<Nota> findByProfessore(Professore professore);

    List<Nota> findByRegistro(Registro registro);

    List<Nota> findByStudente_Matricola(Long matricola);

}
