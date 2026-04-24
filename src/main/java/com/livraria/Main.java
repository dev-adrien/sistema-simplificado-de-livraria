package com.livraria;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciar cliente
        Cliente c1 = new Cliente("Júlio", "julio@ifce.edu.br", 500.0);

        // 2. Instanciar diversos tipos de livros
        Livro l1 = new LivroTI("Arquitetura Limpa", 120.0, "Geral");
        Livro l2 = new LivroAventura("O Senhor dos Anéis", 80.0, true);
        Livro l3 = new LivroRomance("Orgulho e Preconceito", 50.0, "Romance clássico");
        Livro l4 = new LivroFantasia("Harry Potter", 60.0, "Mundo Bruxo");
        Livro l5 = new LivroTI("Java Efetivo", 150.0, "Java");

        // 3. Gerenciar carrinho
        CarrinhoCompras carrinho = new CarrinhoCompras(c1);

        // Testando sobrecarga
        carrinho.adicionarLivro(l1);
        carrinho.adicionarLivro(List.of(l2, l3, l4, l5));

        /// Consultando detalhes dos livros no carrinho
        Livro.ResumoLivros(carrinho.getLivros());

        // 4 Exibir relatório e finalizar compra
        try {

            System.out.println("\nTotal do carrinho: R$ " + carrinho.calcularTotal());
            carrinho.finalizarCompra();

        } catch (IllegalStateException e) {
            System.out.println("Erro ao finalizar compra: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de argumento: " + e.getMessage());
        }
    }
}