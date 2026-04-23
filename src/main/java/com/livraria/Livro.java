package com.livraria;

public class Livro {
    private String titulo;
    private String autor;
    private String anoPublicacao;
    private double precoBase;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public String exibirDetalhes() {
        return "Título: " + titulo + "\n" +
               "Autor: " + autor + "\n" +
               "Ano de Publicação: " + anoPublicacao + "\n" +
               "Preço Base: R$ " + precoBase + "\n";
    }

    public double calcularPrecoVenda() {
        return precoBase;
    }
}
