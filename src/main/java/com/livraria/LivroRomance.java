package com.livraria;

public class LivroRomance extends Livro {
    private String subgenero;

    public LivroRomance(String titulo, double precoBase, String subgenero) {
        super(titulo, precoBase);
        setSubgenero(subgenero);
    }

    public String getSubgenero() {
        return subgenero;
    }

    public void setSubgenero(String subgenero) {
        if (subgenero.isEmpty()) {
            this.subgenero = "Não informado";
        } else {
            this.subgenero = subgenero;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Subgênero: " + subgenero + "\n";
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 0.95;
    }
}
