package projeto_LPA.classeAbstrata;

public class Objeto_veiculo {

	public static void main(String[] args) {
		
		Carro ferrari = new Carro("00000", "F1", "Vermelho", 2023);
		ferrari.ligar();
		ferrari.acelerar();
		ferrari.virar();
		ferrari.frear();
		
		System.out.println("----------------------");
		
		onibus marcopolo = new onibus("11111", "XB1", "Prata", 2020);
		marcopolo.ligar();
		marcopolo.acelerar();
		marcopolo.virar();
		marcopolo.frear();

	}

}
