package br.edu.infnet.thiagonogueira.at;

import java.util.Scanner;

public class Ex04 {
	
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite seu nome: ");
		String nome = in.nextLine();
		System.out.println("Digite o valor do empréstimo: ");
		double emprestimo = in.nextDouble();
		
		int parcelas;
		
		do {
			System.out.println("Deseja pagar em quantas parcelas? (mínimo 6 e máximo 48): ");
			parcelas = in.nextInt();
		} while (parcelas < 6 || parcelas > 48);
		
		double jurosMensal = 0.03;
		double jurosTotal = emprestimo * jurosMensal * parcelas;
		double valorTotal = emprestimo + jurosTotal;
		double valorMensal = valorTotal / parcelas;
		
		System.out.println("----------------------------------------------");
		System.out.println("Cliente: " + nome);
		System.out.println("Valor do empréstimo: " + emprestimo);
		System.out.println("Quantidade de parcelas: " + parcelas);
		System.out.println("Valor total pago: " + valorTotal);
		System.out.println("Valor da parcela mensal: " + valorMensal);
		System.out.println("----------------------------------------------");

		in.close();
	}
}
