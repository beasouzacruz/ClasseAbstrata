package ClasseAbstrata;

public class PrincipalAnimais {

	public static void main(String[] args) {

		Lobo lobo = new Lobo("akira", "Femea", "cani lupos");
		lobo.caminhar();
		lobo.correr();
		lobo.dormir();
		lobo.emitirSom();

		System.out.println("---------------------------------------");

		Leao leao = new Leao("Nala", "Femea", "leao africano");
		leao.caminhar();
		leao.correr();
		leao.dormir();
		leao.emitirSom();

		System.out.println("---------------------------------------");

		Tigre tigre = new Tigre("Rajah", "Femea", "tigre de bengala");
		tigre.caminhar();
		tigre.correr();
		tigre.dormir();
		tigre.emitirSom();

		System.out.println("---------------------------------------");

		Cachorro cachorro = new Cachorro("Mel", "Femea", "dachshund");
		cachorro.caminhar();
		cachorro.correr();
		cachorro.dormir();
		cachorro.emitirSom();

		System.out.println("---------------------------------------");

		Gato gato = new Gato("Luna", "Femea", "gato siames");
		gato.caminhar();
		gato.correr();
		gato.dormir();
		gato.emitirSom();
	}
}