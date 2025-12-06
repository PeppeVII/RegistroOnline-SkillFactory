package com.skillfactory.RegistroOnline.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "compiti")
public class Compito {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descrizione;
    private LocalDate dataConsegna;

    @ManyToOne
    @JoinColumn(name = "professore_id")
    private Professore professore;

    @ManyToOne
    @JoinColumn(name = "classe")
    private Registro registro;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public LocalDate getDataConsegna() {
		return dataConsegna;
	}

	public void setDataConsegna(LocalDate dataConsegna) {
		this.dataConsegna = dataConsegna;
	}

	public Professore getProfessore() {
		return professore;
	}

	public void setProfessore(Professore professore) {
		this.professore = professore;
	}

	public Registro getRegistro() {
		return registro;
	}

	public void setRegistro(Registro registro) {
		this.registro = registro;
	}

    
}
