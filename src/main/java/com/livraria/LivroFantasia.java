package com.livraria;

public class LivroFantasia extends Livro {
    private String mundoImaginario;

    public LivroFantasia(String titulo, double precoBase, String mundoImaginario) {
        super(titulo, precoBase);
        setMundoImaginario(mundoImaginario);
    }

    public String getMundoImaginario() {
        return mundoImaginario;
    }

    public void setMundoImaginario(String mundoImaginario) {
        if (mundoImaginario.isEmpty()) {
            this.mundoImaginario = "Não informado";
        } else {
            this.mundoImaginario = mundoImaginario;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Mundo Imaginário: " + mundoImaginario + "\n";
    }
}
