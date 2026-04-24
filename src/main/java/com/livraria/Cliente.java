package com.livraria;

public class Cliente {
    private final String nome;
    private String email;
    private double saldoCarteira;

    public Cliente(String nome, String email, double saldoCarteira) {
        this.nome = nome;
        setEmail(email);
        setSaldoCarteira(saldoCarteira);
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!email.contains("@") && !email.contains(".")) {
            throw new IllegalArgumentException(">>> Erro: o email deve ser válido e conter '@' e '.'");
        }
        this.email = email;
    }

    public double getSaldoCarteira() {
        return saldoCarteira;
    }

    public void setSaldoCarteira(double saldoCarteira) {
        if (saldoCarteira < 0 || Double.isNaN(saldoCarteira)) {
            this.saldoCarteira = 0.0;
            throw new IllegalArgumentException(">>> Erro: o saldo da carteira deve ser um número positivo.");
        }
        this.saldoCarteira = saldoCarteira;
    }

    public void debitarSaldo(double valor) {
        this.saldoCarteira -= valor;
    }
}