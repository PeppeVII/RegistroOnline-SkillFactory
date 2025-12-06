package com.skillfactory.RegistroOnline.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "professori")
public class Professore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cognome;
    private String materia;

    @ManyToMany(mappedBy = "professori")
    private List<Registro> registri;
    
    @ManyToMany
    @JoinTable(
            name = "professore_titoli",
            joinColumns = @JoinColumn(name = "professore_id"),
            inverseJoinColumns = @JoinColumn(name = "titolo_id")
    )
    private List<TitoloStudio> titoliStudio;

    public List<TitoloStudio> getTitoliStudio() {
        return titoliStudio;
    }

    public void setTitoliStudio(List<TitoloStudio> titoliStudio) {
        this.titoliStudio = titoliStudio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public List<Registro> getRegistri() { return registri; }
    public void setRegistri(List<Registro> registri) { this.registri = registri; }
}


