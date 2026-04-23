package com.livraria;

public class LivroRomance extends Livro {
    private String subgenero;

    public LivroRomance(String titulo, double precoBase, String subgenero) {
        super(titulo, precoBase);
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

