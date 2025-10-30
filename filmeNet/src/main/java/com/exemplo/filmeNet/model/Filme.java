package com.exemplo.filmeNet.model;

import jakarta.persistence.*;

@Entity
@Table(name="filmes")
public class Filme
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer ano;

    @ManyToOne
    @JoinColumn(name = "idGenero")
    private Genero genero;

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }

    public Integer getAno() {
        return ano;
    }

    public Genero getGenero() {
        return genero;
    }



    public Filme(DadosCadastroFilme dados) {
        this.nome = dados.nome();
        this.ano = dados.ano();
        this.genero = dados.genero();
    }

    public Filme(){}

    public void atualizaDados(DadosAlteracaoFilme dados)
    {
        this.nome = dados.nome();
        this.ano = dados.ano();
        this.genero = dados.genero();
    }
}