package projeto_LPA.classeAbstrata;

public class objetoAnimal {

	public static void main(String[] args) {
	
		
		Lobo animal1 = new Lobo();
		Leao animal2 = new Leao();
		Tigre animal3 = new Tigre();
		Cachorro animal4 = new Cachorro();
		Gato animal5 = new Gato();
		
		
		System.out.println("-------- LOBO --------");
		animal1.dormir();
		animal1.correr();
		animal1.caminhar();
		animal1.emitirSom();

		System.out.println("-------- LEÃO --------");		
		animal2.dormir();
		animal2.correr();
		animal2.caminhar();
		animal2.emitirSom();
			
		System.out.println("-------- TIGRE --------");	
		animal3.dormir();
		animal3.correr();
		animal3.caminhar();
		animal3.emitirSom();
		
		System.out.println("-------- CACHORRO --------");
		animal4.dormir();
		animal4.correr();
		animal4.caminhar();
		animal4.emitirSom();
		
		System.out.println("-------- GATO --------");
		animal5.dormir();
		animal5.correr();
		animal5.caminhar();
		animal5.emitirSom();

	}

}