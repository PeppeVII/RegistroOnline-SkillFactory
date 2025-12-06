package com.skillfactory.RegistroOnline.model;


import jakarta.persistence.*;

@Entity
@Table(name = "note")
public class Nota {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String contenuto;
    
    @Column(nullable = false)
    private boolean daStudente = false;

    @ManyToOne
    @JoinColumn(name = "studente_id", nullable = false)
    private Studente studente;

    @ManyToOne
    @JoinColumn(name = "professore_id", nullable = false)
    private Professore professore;

    @ManyToOne
    @JoinColumn(name = "classe", nullable = false)
    private Registro registro;

    // getter e setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Studente getStudente() {
        return studente;
    }

    public void setStudente(Studente studente) {
        this.studente = studente;
    }

    public String getContenuto() {
        return contenuto;
    }

    public void setContenuto(String contenuto) {
        this.contenuto = contenuto;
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
	
	public boolean isDaStudente() {
	    return daStudente;
	}

	public void setDaStudente(boolean daStudente) {
	    this.daStudente = daStudente;
	}

   
}
