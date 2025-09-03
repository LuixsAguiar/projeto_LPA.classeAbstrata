package projeto_LPA.classeAbstrata;

public class Leao extends Animal{
	
	public Leao(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}

	@Override
	public void dormir() {
		System.out.println("O Leao está dormindo");
	}

	@Override
	public void correr() {
		System.out.println("O Leao está correndo");
	}

	@Override
	public void caminhar() {
		System.out.println("O Leao está caminhando");
	}

	@Override
	public void emitirSom() {
		System.out.println("O Leao está rugindo");
	}
}

