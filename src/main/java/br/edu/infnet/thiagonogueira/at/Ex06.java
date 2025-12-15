package br.edu.infnet.thiagonogueira.at;

import br.edu.infnet.thiagonogueira.at.model.domain.Veiculo;

public class Ex06 {

	public static void main(String[] args) {
		
	Veiculo veiculo1 = new Veiculo("ABC1234", "Fusca", 1950, 120000);
	Veiculo veiculo2 = new Veiculo("VXZ9874", "Gol", 2005, 100000);
	
	veiculo1.exibirDetalhes();
	veiculo1.registrarViagem(5000);
	veiculo1.exibirDetalhes();

	veiculo2.exibirDetalhes();
	veiculo2.registrarViagem(2500);
	veiculo2.exibirDetalhes();
	}
}
