package com.livraria;

public class LivroAventura extends Livro {
    private boolean temMapaIlustrado;

    public LivroAventura(String titulo, double precoBase, boolean temMapaIlustrado) {
        super(titulo, precoBase);
        setTemMapaIlustrado(temMapaIlustrado);
    }

    public boolean isTemMapaIlustrado() {
        return temMapaIlustrado;
    }

    public void setTemMapaIlustrado(boolean temMapaIlustrado) {
        this.temMapaIlustrado = temMapaIlustrado;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Tem mapa ilustrado: " + (temMapaIlustrado ? "Sim" : "Não") + "\n";
        // operador ternário para mostrar se tem mapa ilustrado
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 1.10;
    }
}
