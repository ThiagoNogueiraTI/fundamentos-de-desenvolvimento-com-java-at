package br.edu.infnet.thiagonogueira.at;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite seu nome: ");
		String nome = in.nextLine();
		
		boolean temMaiuscula = false;
		boolean temNumero = false;
		boolean temCaractereEspecial = false;
		boolean temCaracterMinimo = false;
		boolean senhaValidada = false;
		
		do {
			System.out.println("Digite uma senha: ");
			String senha = in.nextLine();
			
			if(senha.length() < 8) {
			System.out.println("A senha deve conter no mínimo 8 caracteres");
			} else {
				temCaracterMinimo = true;
			}
				
			for (int i = 0; i < senha.length(); i++) {
				char letra = senha.charAt(i);
				if(Character.isUpperCase(letra)){
					temMaiuscula = true;
				}
				if(Character.isDigit(letra)) {
					temNumero = true;
				}
				if(!Character.isLetterOrDigit(letra)) {
					temCaractereEspecial = true;
				}
			}
			
			if(!temMaiuscula) {
				System.out.println("A senha deve conter pelo menos uma letra maiúscula");
			}
			if(!temNumero) {
				System.out.println("A senha deve conter pelo menos um número");
			}
			if(!temCaractereEspecial) {
				System.out.println("A senha deve conter pelo menos um caractere especial");
			}
			
			if(temMaiuscula && temNumero && temCaractereEspecial && temCaracterMinimo) {
				senhaValidada = true;
				System.out.println(nome + " sua senha foi validada com sucesso");
			} else {
				temMaiuscula = false;
				temNumero = false;
				temCaractereEspecial = false;
				temCaracterMinimo = false;
			}
				
		} while (senhaValidada == false);
		in.close();
	}
}
