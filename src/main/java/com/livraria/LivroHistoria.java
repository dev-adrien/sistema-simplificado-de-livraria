package com.livraria;

public class LivroHistoria extends Livro {
    private String periodoHistorico;

    public LivroHistoria(String titulo, double precoBase, String periodoHistorico) {
        super(titulo, precoBase);
        this.periodoHistorico = periodoHistorico;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Período Histórico: " + periodoHistorico + "\n";
    }
}

