package com.livraria;

public class LivroFantasia extends Livro {
    private String mundoImaginario;

    public LivroFantasia(String titulo, String autor, String mundoImaginario) {
        super(titulo, autor);
        this.mundoImaginario = mundoImaginario;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Mundo Imaginário: " + mundoImaginario + "\n";
    }
}

