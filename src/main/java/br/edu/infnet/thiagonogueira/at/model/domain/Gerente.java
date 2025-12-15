package br.edu.infnet.thiagonogueira.at.model.domain;

public class Gerente extends Funcionario{

	public Gerente(String nome, double salarioBase) {
		super(nome, salarioBase);
	}

	@Override
	public double calcularSalario() {
		return salarioBase * 1.2;
	}	
}