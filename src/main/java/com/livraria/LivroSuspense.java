package com.livraria;

public class LivroSuspense extends Livro {
    private int nivelClimax;

    public LivroSuspense(String titulo, String autor, int nivelClimax) {
        super(titulo, autor);
        this.nivelClimax = nivelClimax;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Nível de Clímax: " + nivelClimax + "\n";
    }
}

