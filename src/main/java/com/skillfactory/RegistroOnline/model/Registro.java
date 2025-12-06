package com.skillfactory.RegistroOnline.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "registri")
public class Registro {

    @Id
    private String classe;

    private int numeroStudenti;

    @OneToMany(mappedBy = "registro")
    private List<Studente> studenti;

    @ManyToMany
    @JoinTable(
        name = "registro_professori",
        joinColumns = @JoinColumn(name = "classe"),
        inverseJoinColumns = @JoinColumn(name = "professore_id")
    )
    private List<Professore> professori;

    @OneToMany(mappedBy = "registro")
    private List<Voto> voti;

    @OneToMany(mappedBy = "registro")
    private List<Presenza> presenze;

    @OneToMany(mappedBy = "registro")
    private List<Compito> compiti;

    // GETTER & SETTER
    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public int getNumeroStudenti() { return numeroStudenti; }
    public void setNumeroStudenti(int numeroStudenti) { this.numeroStudenti = numeroStudenti; }

    public List<Studente> getStudenti() { return studenti; }
    public void setStudenti(List<Studente> studenti) { this.studenti = studenti; }

    public List<Professore> getProfessori() { return professori; }
    public void setProfessori(List<Professore> professori) { this.professori = professori; }

    public List<Voto> getVoti() { return voti; }
    public void setVoti(List<Voto> voti) { this.voti = voti; }

    public List<Presenza> getPresenze() { return presenze; }
    public void setPresenze(List<Presenza> presenze) { this.presenze = presenze; }

    public List<Compito> getCompiti() { return compiti; }
    public void setCompiti(List<Compito> compiti) { this.compiti = compiti; }
}

