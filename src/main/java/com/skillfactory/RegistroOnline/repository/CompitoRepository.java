package com.skillfactory.RegistroOnline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillfactory.RegistroOnline.model.Compito;
import com.skillfactory.RegistroOnline.model.Professore;
import com.skillfactory.RegistroOnline.model.Registro;
import java.util.List;

public interface CompitoRepository extends JpaRepository<Compito, Long> {

    List<Compito> findByProfessore(Professore professore);

    List<Compito> findByRegistro(Registro registro);

    List<Compito> findByRegistroClasse(String classe);
}
