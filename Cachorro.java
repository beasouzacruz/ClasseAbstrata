package ClasseAbstrata;

public class Cachorro extends Animal02 {

	public Cachorro(String nome, String sexo, String raca) {
		super(nome, sexo, raca);

	}

	@Override
	public void dormir() {
		System.out.println("o cachorro esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o cachorro esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o cachorro esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o cachorro esta latindo");
	}

}
