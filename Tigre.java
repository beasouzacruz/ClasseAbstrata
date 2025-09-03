package ClasseAbstrata;

public class Tigre extends Animal02 {

	public Tigre(String nome, String sexo, String raca) {
		super(nome, sexo, raca);

	}

	@Override
	public void dormir() {
		System.out.println("o tigre esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o tigre esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o tigre esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o tigre esta ronronando");
	}

}
