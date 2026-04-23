package com.livraria;

public class LivroSuspense extends Livro {
    private int nivelClimax;

    public LivroSuspense(String titulo, double precoBase, int nivelClimax) {
        super(titulo, precoBase);
        setNivelClimax(nivelClimax);
    }

    public int getNivelClimax() {
        return nivelClimax;
    }

    public void setNivelClimax(int nivelClimax) {
        if (nivelClimax < 0) {
            this.nivelClimax = 0;
        } else {
            this.nivelClimax = nivelClimax;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Nível de Clímax: " + nivelClimax + "\n";
    }
}
