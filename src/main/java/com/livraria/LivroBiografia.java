package com.livraria;

public class LivroBiografia extends Livro {
    private String personalidade;

    public LivroBiografia(String titulo, double precoBase, String personalidade) {
        super(titulo, precoBase);
        this.personalidade = personalidade;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Personalidade: " + personalidade + "\n";
    }
}

