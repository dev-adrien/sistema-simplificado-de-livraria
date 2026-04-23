package com.livraria;

public class LivroHistoria extends Livro {
    private String periodoHistorico;

    public LivroHistoria(String titulo, double precoBase, String periodoHistorico) {
        super(titulo, precoBase);
        setPeriodoHistorico(periodoHistorico);
    }

    public String getPeriodoHistorico() {
        return periodoHistorico;
    }

    public void setPeriodoHistorico(String periodoHistorico) {
        if (periodoHistorico.isEmpty()) {
            this.periodoHistorico = "Não informado";
        } else {
            this.periodoHistorico = periodoHistorico;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Período Histórico: " + periodoHistorico + "\n";
    }
}
