package br.edu.infnet.thiagonogueira.at;

import br.edu.infnet.thiagonogueira.at.model.domain.Estagiario;
import br.edu.infnet.thiagonogueira.at.model.domain.Gerente;

public class Ex08 {

	public static void main(String[] args) {
		
		Gerente gerente = new Gerente("Joao", 10000);
		Estagiario estagiario =  new Estagiario("Carlos", 4500);
	
		System.out.println("O salário final do gerente é de: " + gerente.calcularSalario());
		System.out.println("O salário final do estagiário é de: " + estagiario.calcularSalario());
	}
}
