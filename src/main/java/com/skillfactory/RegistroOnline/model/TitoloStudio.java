package com.skillfactory.RegistroOnline.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "titoli_studio")
public class TitoloStudio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    private String descrizione;

    @ManyToMany(mappedBy = "titoliStudio")
    private List<Professore> professori;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public List<Professore> getProfessori() {
        return professori;
    }
    public void setProfessori(List<Professore> professori) {
    	this.professori = professori;
    	}
    
    
}

