package ClasseAbstrata;

public class Gato extends Animal02 {

	public Gato(String nome, String sexo, String raca) {
		super(nome, sexo, raca);

	}

	@Override
	public void dormir() {
		System.out.println("o gato esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o gato esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o gato esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o gato esta miando");
	}

}
