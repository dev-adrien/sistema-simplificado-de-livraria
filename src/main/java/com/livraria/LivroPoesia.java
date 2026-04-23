package com.livraria;

public class LivroPoesia extends Livro {
    private String tipoMetrica;

    public LivroPoesia(String titulo, String autor, String tipoMetrica) {
        super(titulo, autor);
        this.tipoMetrica = tipoMetrica;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Tipo de Métrica: " + tipoMetrica + "\n";
    }
}

