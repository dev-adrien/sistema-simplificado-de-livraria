package com.livraria;

import java.util.List;

public class Main {
    public static void imprimirResumoLivros(List<Livro> livros) {
        for (Livro livro : livros) {
            System.out.println("Título: " + livro.getTitulo() + " | Preço Final: R$ " + String.format("%.2f", livro.calcularPrecoVenda()));
        }
    }

    public static void main(String[] args) {

    }
}