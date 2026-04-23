package com.livraria;

public class LivroBiografia extends Livro {
    private String personalidade;

    public LivroBiografia(String titulo, String autor, String personalidade) {
        super(titulo, autor);
        this.personalidade = personalidade;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Personalidade: " + personalidade + "\n";
    }
}

