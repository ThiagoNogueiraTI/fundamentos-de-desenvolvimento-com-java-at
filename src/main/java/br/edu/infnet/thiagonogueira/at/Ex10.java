package br.edu.infnet.thiagonogueira.at;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.edu.infnet.thiagonogueira.at.model.domain.Compra;

public class Ex10 {
	
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		List<Compra> compras = new ArrayList<Compra>();
		
		for (int i = 1; i < 4 ; i++) {
			System.out.println("Digite o nome do produto " + i + ": ");
			String produto = in.nextLine();
			System.out.println("Digite a quantidade do produto " + i + ": ");
			int quantidade = in.nextInt();
			System.out.println("Digite o preço unitário do produto " + i + ": ");
			double preco = in.nextDouble();
			in.nextLine();
			
			compras.add(new Compra(produto, quantidade, preco));
		}
		
		try {
			FileWriter file = new FileWriter("compras.txt");
			BufferedWriter gravacao = new BufferedWriter(file);
			
			for (Compra compra : compras) {
				gravacao.write(compra.getProduto() + ";" + compra.getQuantidade() + ";" + compra.getPreco());
				gravacao.newLine();
			}
			
			gravacao.close();
			
		}catch (Exception e) {
			System.err.println("Erro ao gravar no arquivo!");
		}
		
		try {
			FileReader file = new FileReader("compras.txt");
			BufferedReader leitura = new BufferedReader(file);
			
			String linha = leitura.readLine();
			String[] campos = null;
			
			while (linha != null) {
				campos = linha.split(";");
				
				System.out.println("Produto: " + campos[0]);
				System.out.println("Quantidade: " + campos[1]);
				System.out.println("Preço unitário: " + campos[2]);
				
				linha = leitura.readLine();
			}
			
			leitura.close();
			
		} catch(FileNotFoundException e) {
			System.err.println("Não foi possível encontrar o arquvio de compras!");
		} catch(IOException e) {
			System.err.println("Erro ao ler o arquivo!");
		}
		in.close();
	}
}

