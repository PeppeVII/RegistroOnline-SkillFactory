package com.skillfactory.RegistroOnline.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "studenti")
public class Studente extends Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matricola;

    @ManyToOne
    @JoinColumn(name = "classe")
    private Registro registro;
    
    @OneToMany(mappedBy = "studente")
    private List<Voto> voti;

    @OneToMany(mappedBy = "studente")
    private List<Presenza> presenze;

    public Long getMatricola() { return matricola; }
    public void setMatricola(Long matricola) { this.matricola = matricola; }

    public Registro getRegistro() { return registro; }
    public void setRegistro(Registro registro) { this.registro = registro; }

    public List<Voto> getVoti() { return voti; }
    public void setVoti(List<Voto> voti) { this.voti = voti; }

    public List<Presenza> getPresenze() { return presenze; }
    public void setPresenze(List<Presenza> presenze) { this.presenze = presenze; }
}
