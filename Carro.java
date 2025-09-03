package projeto_LPA.classeAbstrata;

public class Carro extends veiculos {

	public Carro(String placa, String modelo, String cor, int ano) {
		super(placa, modelo, cor, ano);
	}

	@Override
	public void ligar() {
		System.out.println("O caro está ligado");
	}

	@Override
	public void acelerar() {
		System.out.println("O carro está acelerando");
	}

	@Override
	public void virar() {
		System.out.println("O carro está virando");
	}

	@Override
	public void frear() {
		System.out.println("O carro está freando");
	}
}
