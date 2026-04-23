package com.livraria;

public class LivroFantasia extends Livro {
    private String mundoImaginario;

    public LivroFantasia(String titulo, double precoBase, String mundoImaginario) {
        super(titulo, precoBase);
        this.mundoImaginario = mundoImaginario;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Mundo Imaginário: " + mundoImaginario + "\n";
    }
}

