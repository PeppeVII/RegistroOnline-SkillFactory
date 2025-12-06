package com.skillfactory.RegistroOnline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillfactory.RegistroOnline.model.*;

public interface VotoRepository extends JpaRepository<Voto, Long>{
	
	 	List<Voto> findByStudente(Studente studente);

	    List<Voto> findByProfessore(Professore professore);

	    List<Voto> findByRegistro(Registro registro);

	    List<Voto> findByStudenteAndProfessore(Studente studente, Professore professore);

	    List<Voto> findByStudenteMatricola(Long matricola);

}
