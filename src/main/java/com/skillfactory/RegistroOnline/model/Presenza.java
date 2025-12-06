package com.skillfactory.RegistroOnline.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "presenze")
public class Presenza {
	
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate data;
    private boolean presente;
    
    @Column(nullable = false)
    private boolean confermataDaStudente = false;

    @ManyToOne
    @JoinColumn(name = "studente_id")
    private Studente studente;

    @ManyToOne
    @JoinColumn(name = "classe")
    private Registro registro;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public boolean isPresente() {
		return presente;
	}

	public void setPresente(boolean presente) {
		this.presente = presente;
	}

	public boolean isConfermataDaStudente() {
		return confermataDaStudente;
	}

	public void setConfermataDaStudente(boolean confermataDaStudente) {
		this.confermataDaStudente = confermataDaStudente;
	}

	public Studente getStudente() {
		return studente;
	}

	public void setStudente(Studente studente) {
		this.studente = studente;
	}

	public Registro getRegistro() {
		return registro;
	}

	public void setRegistro(Registro registro) {
		this.registro = registro;
	}

    
}
