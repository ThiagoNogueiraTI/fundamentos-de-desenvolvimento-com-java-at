package br.edu.infnet.thiagonogueira.at;

import java.util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite o seu nome: ");
		String nome = in.nextLine();
		System.out.println("Digite seu salário mensal: ");
		double salario = in.nextDouble();
		
		double salarioAnual = salario * 12;
		double imposto;
		double faixa1 = 22847.76;
		double faixa2 = 33919.80;
		double faixa3 = 45012.60;
		
		if(salarioAnual <= faixa1) {
			imposto = 0;
		} else if(salarioAnual > faixa1 && salarioAnual <= faixa2) {
			imposto = salarioAnual * 0.075;
		} else if(salarioAnual > faixa2 && salarioAnual <= faixa3) {
			imposto = salarioAnual * 0.15; 
		} else {
			imposto = salarioAnual * 0.275;
		} 
		
		double salarioLiquido = salarioAnual - imposto;
		
		System.out.println("------------------------------------");
		System.out.println("Dados de imposto de " + nome);
		System.out.println("Salário bruto anual: " + salarioAnual + " reais");
		System.out.println("Imposto a ser pago: " + String.format("%.2f", imposto) + " reais");
		System.out.println("Salário líquido: " + String.format("%.2f", salarioLiquido) + " reais");
		System.out.println("------------------------------------");
		
		in.close();
	}
}
