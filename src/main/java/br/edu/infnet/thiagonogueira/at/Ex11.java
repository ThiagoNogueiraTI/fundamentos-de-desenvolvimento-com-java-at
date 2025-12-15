package br.edu.infnet.thiagonogueira.at;

import java.util.Random;
import java.util.Scanner;

public class Ex11 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		Random random = new Random();
		
		int[] numerosSorteados = new int[6];
		
		for (int i = 0; i < 6; i++) {
			numerosSorteados[i] = random.nextInt(60) + 1;
		}
				
		int[] numerosUsuario = new int[6];
		
		for (int i = 0; i < 6; i++) {
			System.out.println("Digite um número entre 1 e 60");
			numerosUsuario[i] = in.nextInt();
			System.out.println("Número armazenado...");
		}
		
		int acertos = 0;
		
		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 6; j++) {
				if(numerosSorteados[i] == numerosUsuario[j]) {
					acertos += 1;
				}
			}
		}
		
		System.out.println("---------------------------------------");
		System.out.println("Números sorteados: ");
		System.out.print(numerosSorteados[0]);
		
		for (int i = 1; i < 6; i++) {
			System.out.print(" , " + numerosSorteados[i]);
		}
		
		System.out.println();
		System.out.println();
		System.out.println("Números do usuário: ");
		System.out.print(numerosUsuario[0]);
		
		for (int i = 1; i < 6; i++) {
			System.out.print(" , " + numerosUsuario[i]);
		}
		
		System.out.println();
		System.out.println();
		System.out.println("Total de acertos: " + acertos);
		System.out.println("---------------------------------------");

		in.close();
	}
}
