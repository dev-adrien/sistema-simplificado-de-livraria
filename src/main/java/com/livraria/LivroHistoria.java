package com.livraria;

public class LivroHistoria extends Livro {
    private String periodoHistorico;

    public LivroHistoria(String titulo, String autor, String periodoHistorico) {
        super(titulo, autor);
        this.periodoHistorico = periodoHistorico;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Período Histórico: " + periodoHistorico + "\n";
    }
}

