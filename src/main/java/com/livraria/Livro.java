package com.livraria;

import java.util.List;

public class Livro {
    private final String titulo;
    private String autor;
    private String anoPublicacao;
    private double precoBase;

    public Livro(String titulo, double precoBase) {
        this.titulo = titulo;
        setPrecoBase(precoBase);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor.isEmpty()) {
            this.autor = "Não informado";
        } else {
            this.autor = autor;
        }
    }

    public String getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao) {
        if (anoPublicacao.isEmpty()) {
            this.anoPublicacao = "Não informado";
        } else {
            this.anoPublicacao = anoPublicacao;
        }
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase < 0 || Double.isNaN(precoBase)) {
            this.precoBase = 0.0;
            throw new IllegalArgumentException("O preço base deve ser um número positivo.");
        }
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

    public static void ResumoLivros(List<Livro> livros) {
        for (Livro livro : livros) {
            System.out.println("Título: " + livro.getTitulo() + " | Preço Final: R$ " + String.format("%.2f", livro.calcularPrecoVenda()));
        }
    }
}
