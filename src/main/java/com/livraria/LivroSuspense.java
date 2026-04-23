package com.livraria;

public class LivroSuspense extends Livro {
    private int nivelClimax;

    public LivroSuspense(String titulo, double precoBase, int nivelClimax) {
        super(titulo, precoBase);
        this.nivelClimax = nivelClimax;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Nível de Clímax: " + nivelClimax + "\n";
    }
}

