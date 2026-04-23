package com.livraria;

public class LivroPoesia extends Livro {
    private String tipoMetrica;

    public LivroPoesia(String titulo, double precoBase, String tipoMetrica) {
        super(titulo, precoBase);
        this.tipoMetrica = tipoMetrica;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Tipo de Métrica: " + tipoMetrica + "\n";
    }
}

