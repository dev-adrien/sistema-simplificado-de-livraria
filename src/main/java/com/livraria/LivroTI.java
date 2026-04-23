package com.livraria;

public class LivroTI extends Livro {
    private String linguagemPrincipal;

    public LivroTI(String titulo, double precoBase, String linguagemPrincipal) {
        super(titulo, precoBase);
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Linguagem Principal: " + linguagemPrincipal + "\n";
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 0.85;
    }
}

