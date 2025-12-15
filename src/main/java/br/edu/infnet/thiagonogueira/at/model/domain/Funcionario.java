package br.edu.infnet.thiagonogueira.at.model.domain;

public class Funcionario {
	
	protected String nome;
	protected double salarioBase;
	
	public Funcionario (String nome, double salarioBase) {
		this.nome = nome;
		this.salarioBase = salarioBase;
	}
	
	public double calcularSalario() {
		return salarioBase;
	}
}
