package br.edu.infnet.thiagonogueira.at.model.domain;

public class ContaBancaria {

	private String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldo) {
		this.titular = titular;
		this.saldo = saldo;
	}
	
	public void depositar(double valor) {
		saldo += valor;
		System.out.println("Depósito realizado com sucesso no valor de " + valor);
	}
	
	public void sacar(double valor) {
		if(saldo >= valor) {
			saldo -= valor;
			System.out.println("Saque realizado com sucesso no valor de " + valor);
		} else {
			System.out.println("Saldo insuficiente");
		}
	}
	
	public void exibirSaldo() {
		System.out.println("--------------------------------------------------");
		System.out.println("Titular: " + titular);
		System.out.println("Saldo: " + saldo);
		System.out.println("--------------------------------------------------");
	}
}
