package br.edu.infnet.thiagonogueira.at;

import br.edu.infnet.thiagonogueira.at.model.domain.ContaBancaria;

public class Ex09 {
	
	public static void main(String[] args) {
		
		ContaBancaria contaBancaria = new ContaBancaria("Thiago Nogueira", 4500);
		
		contaBancaria.exibirSaldo();
		contaBancaria.depositar(1000);
		contaBancaria.exibirSaldo();
		contaBancaria.sacar(500);
		contaBancaria.exibirSaldo();
	}
}
