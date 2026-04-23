package com.livraria;

public class LivroRomance extends Livro {
    private String subgenero;

    public LivroRomance(String titulo, String autor, String subgenero) {
        super(titulo, autor);
        this.subgenero = subgenero;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Subgênero: " + subgenero + "\n";
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 0.95;
    }
}

