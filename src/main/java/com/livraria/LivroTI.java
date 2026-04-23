package com.livraria;

public class LivroTI extends Livro {
    private String linguagemPrincipal;

    public LivroTI(String titulo, double precoBase, String linguagemPrincipal) {
        super(titulo, precoBase);
        setLinguagemPrincipal(linguagemPrincipal);
    }

    public String getLinguagemPrincipal() {
        return linguagemPrincipal;
    }

    public void setLinguagemPrincipal(String linguagemPrincipal) {
        if (linguagemPrincipal.isEmpty()) {
            this.linguagemPrincipal = "Não informado";
        } else {
            this.linguagemPrincipal = linguagemPrincipal;
        }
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
