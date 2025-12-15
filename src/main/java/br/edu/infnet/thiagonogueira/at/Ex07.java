package br.edu.infnet.thiagonogueira.at;

import java.util.Scanner;

import br.edu.infnet.thiagonogueira.at.model.domain.Aluno;

public class Ex07 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite o nome do aluno: ");
		String nome = in.nextLine();
		System.out.println("Digite a matrícula do aluno: ");
		String matricula = in.nextLine();
		System.out.println("Digite a primeira nota do aluno: ");
		double nota1 = in.nextDouble();
		System.out.println("Digite a segunda nota do aluno: ");
		double nota2 = in.nextDouble();
		System.out.println("Digite a terceira nota do aluno: ");
		double nota3 = in.nextDouble();
		
		Aluno aluno = new Aluno(nome, matricula, nota1, nota2, nota3);
		
		System.out.println("-------------------------------");
		System.out.println("Aluno: " + aluno.getNome());
		System.out.println("Matricula: " + aluno.getMatricula());
		aluno.verificarAprovacao();
		System.out.println("-------------------------------");

		in.close();
	}
}
