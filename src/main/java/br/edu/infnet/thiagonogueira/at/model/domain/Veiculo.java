package br.edu.infnet.thiagonogueira.at.model.domain;

public class Veiculo {

	private String placa;
	private String modelo;
	private int anoDeFabricacao;
	private double quilometragem;
	
	public Veiculo(String placa, String modelo, int anoDeFabricacao, double quilometragem) {
		this.placa = placa;
		this.modelo = modelo;
		this.anoDeFabricacao = anoDeFabricacao;
		this.quilometragem = quilometragem;
	}
	
	public void exibirDetalhes() {
		System.out.println("-------------------------------");
		System.out.println("Dados do veículo");
		System.out.println("Placa: " + placa);
		System.out.println("Modelo: " + modelo);
		System.out.println("Ano de fabricação: " + anoDeFabricacao);
		System.out.println("Quilometragem: " + quilometragem);
		System.out.println("-------------------------------");
	}
	
	public void registrarViagem(double km) {
		quilometragem += km;
		System.out.println("Viagem de " + km + " km registrada");
	}
}
