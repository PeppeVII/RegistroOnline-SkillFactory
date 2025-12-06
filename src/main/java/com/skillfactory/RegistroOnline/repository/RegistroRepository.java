package com.skillfactory.RegistroOnline.repository;

import com.skillfactory.RegistroOnline.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RegistroRepository extends JpaRepository<Registro, String> {

}
