package com.livraria;

public class LivroBiografia extends Livro {
    private String personalidade;

    public LivroBiografia(String titulo, double precoBase, String personalidade) {
        super(titulo, precoBase);
        setPersonalidade(personalidade);
    }

    public String getPersonalidade() {
        return personalidade;
    }

    public void setPersonalidade(String personalidade) {
        if (personalidade.isEmpty()) {
            this.personalidade = "Não informado";
        } else {
            this.personalidade = personalidade;
        }
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + "Personalidade: " + personalidade + "\n";
    }
}
