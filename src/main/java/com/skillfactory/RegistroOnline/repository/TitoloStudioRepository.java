package com.skillfactory.RegistroOnline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillfactory.RegistroOnline.model.TitoloStudio;

public interface TitoloStudioRepository extends JpaRepository<TitoloStudio, Long> {
	
	 TitoloStudio findByNome(String nome);

}
