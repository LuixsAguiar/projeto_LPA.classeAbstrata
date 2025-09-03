package projeto_LPA.classeAbstrata;

public class onibus extends veiculos {
	
	public onibus(String placa, String modelo, String cor, int ano) {
		super(placa, modelo, cor, ano);
	}

	@Override
	public void ligar() {
		System.out.println("O onibus está ligado");
	}

	@Override
	public void acelerar() {
		System.out.println("O onibus está acelerando");
	}

	@Override
	public void virar() {
		System.out.println("O onibus está virando");
	}

	@Override
	public void frear() {
		System.out.println("O onibus está freando");
	}
}


