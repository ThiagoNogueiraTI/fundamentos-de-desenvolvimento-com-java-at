package br.edu.infnet.thiagonogueira.at;

import java.util.Scanner;

public class Ex12 {
	
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		String[] mensagens = new String[10];
		
		System.out.print("Digite o nome do primeiro usuário: ");
		String usuario1 = in.nextLine();
		
		System.out.print("Digite o nome do segundo usuário: ");
		String usuario2 = in.nextLine();
		
		boolean usuario = true;
		String mensagem;
		
		for (int i = 0; i < 10; i++) {
			if (usuario) {
				System.out.print(usuario1 + ", digite sua mensagem: ");
				mensagem = in.nextLine();
				mensagens[i] = usuario1 + ": " + mensagem;
				usuario = !usuario;
			}else {
				System.out.print(usuario2 + ", digite sua mensagem: ");
				mensagem = in.nextLine();
				mensagens[i] = usuario2 + ": " + mensagem;
				usuario = !usuario;
			}
		}
		
		System.out.println("==== Histórico de Mensagens ====");
		for (String mensagemHistorico : mensagens) {
			System.out.println(mensagemHistorico);
		}
		
		System.out.println("Obrigado por utilizarem o sistem! Boa sorte para vocês!");
		
		in.close();
	}
}
