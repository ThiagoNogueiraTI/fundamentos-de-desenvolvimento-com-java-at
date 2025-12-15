package br.edu.infnet.thiagonogueira.at.model.domain;

public class Estagiario extends Funcionario {

	public Estagiario(String nome, double salarioBase) {
		super(nome, salarioBase);
	}

	@Override
	public double calcularSalario() {
		return salarioBase * 1.1;
	}
}
