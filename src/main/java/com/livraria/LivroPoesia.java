package com.livraria;

public class LivroPoesia extends Livro {
    private String tipoMetrica;

    public LivroPoesia(String titulo, double precoBase, String tipoMetrica) {
        super(titulo, precoBase);
        setTipoMetrica(tipoMetrica);
    }

    public String getTipoMetrica() {
        return tipoMetrica;
    }

    public void setTipoMetrica(String tipoMetrica) {
        if (tipoMetrica.isEmpty()) {
            this.tipoMetrica = "Não informado";
        } else {
            this.tipoMetrica = tipoMetrica;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Tipo de Métrica: " + tipoMetrica + "\n";
    }
}
