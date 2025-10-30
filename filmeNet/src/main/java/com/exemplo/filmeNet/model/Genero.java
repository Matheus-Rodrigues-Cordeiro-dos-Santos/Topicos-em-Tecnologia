package com.exemplo.filmeNet.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Genero")
public class Genero
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGenero;
    private String nomeGenero;

    @OneToMany(mappedBy = "genero")
    private List<Filme> listaFilme = new ArrayList<>();

    public Genero(){}

    public Genero(DadosCadastroGenero dados)
    {
        this.nomeGenero = dados.nomeGenero();
    }

    public Long getIdGenero() {
        return idGenero;
    }

    public String getNomeGenero() {
        return nomeGenero;
    }

    public List<Filme> getListaFilme() {
        return listaFilme;
    }


}
