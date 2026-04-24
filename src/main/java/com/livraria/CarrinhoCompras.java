package com.livraria;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private final Cliente cliente;
    private List<Livro> livros;

    public CarrinhoCompras(Cliente cliente) {
        this.cliente = cliente;
        this.livros = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public void adicionarLivro(List<Livro> novosLivros) {
        this.livros.addAll(novosLivros);
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Livro livro : livros) {
            total += livro.calcularPrecoVenda();
        }
        return total;
    }

    public void finalizarCompra() {
        double totalCompra = calcularTotal();

        if (cliente.getSaldoCarteira() < totalCompra) {
            throw new IllegalStateException("\n" +
                    "\n-------------------------------------------" +
                    "\nSaldo insuficiente para finalizar a compra." +
                    "\n-------------------------------------------"
            );
        }

        cliente.debitarSaldo(totalCompra);
        System.out.println("\n" +
                "\n-------------------------------------------" +
                "\n      Compra finalizada com sucesso!       " +
                "\n-------------------------------------------" +
                "\nSaldo: R$ " + cliente.getSaldoCarteira());
        livros.clear(); // o clear deixa a lista vazia
    }
}
