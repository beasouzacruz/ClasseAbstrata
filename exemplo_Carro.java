package ClasseAbstrata;

public abstract class exemplo_Carro {

	private String placa;
	private String modelo;
	private String cor;
	private int ano;

	public exemplo_Carro(String placa, String modelo, String cor, int ano) {
		this.placa = placa;
		this.modelo = modelo;
		this.cor = cor;
		this.ano = ano;
	}

	public abstract void acelerar();

	public abstract void frear();

	public abstract void virar();

	public abstract void ligar();
}
