// Nome: José Wynder - RA: 2649780;

public class Principal {
	public static void main(String[] args) {
		Locadora JWVeiculos = Locadora.getLocadora();
		
		
		// INSTANCIANDO VEICULOS -> 
		Carro carro1 = new Carro();
		carro1.setPlaca("ABC1D23");
		carro1.setMarca("TOYOTA");
		carro1.setModelo("Corolla");
		carro1.setAno(2018);
		carro1.setQuilometragem(45_000);
		carro1.setVolumePortaMalas(470);
		carro1.setBlindado(false);
		
		Moto moto1 = new Moto();
		moto1.setPlaca("EFG4H56");
		moto1.setMarca("HONDA");
		moto1.setModelo("CG 160");
		moto1.setAno(2022);
		moto1.setQuilometragem(8_000);
		moto1.setCilindradas(160);
		moto1.setBagageiro(true);
		
		Van van1 = new Van();
		van1.setPlaca("IJK7L89");
		van1.setMarca("MERCEDES_BENZ");
		van1.setModelo("Sprinter");
		van1.setAno(2020);
		van1.setQuilometragem(30_000);
		van1.setCapacidade(15);
		van1.setWifi(true);
		
		
		// SIMULANDO ALUGUEIS -> 
		
		System.out.println("Quero alugar o carro com a placa \"" + carro1.getPlaca() + "\"!");
		System.out.println("Carro disponivel? " + carro1.isDisponivel());
		System.out.println("Aluguel deu certo? " + JWVeiculos.alugar(carro1));
		
		System.out.println("\nQuero alugar o carro com a placa \"" + carro1.getPlaca() + "\"!");
		System.out.println("Carro disponivel? " + carro1.isDisponivel());
		System.out.println("Aluguel deu certo? " + JWVeiculos.alugar(carro1));
		
		
		System.out.println("\nQuero alugar a van com a placa \"" + van1.getPlaca() + "\"!");
		System.out.println("Aluguel deu certo? " + JWVeiculos.alugar(van1));
		
		
		System.out.println("\nQuero alugar a moto com a placa \"" + moto1.getPlaca() + "\"!");
		System.out.println("Aluguel deu certo? " + JWVeiculos.alugar(moto1));
		
		
		
		System.out.println("\nValor total dos alugueis -> \n");
		System.out.printf("Carro: %.2f\n", JWVeiculos.calcularValorTotalAluguel(carro1, 5));
		System.out.printf("Moto: %.2f\n", JWVeiculos.calcularValorTotalAluguel(moto1, 7));
		System.out.printf("Van: %.2f\n\n", JWVeiculos.calcularValorTotalAluguel(van1, 3));
		
		
		
		System.out.println("\nQuero devolver o carro com a placa \"" + carro1.getPlaca() + "\"!");
		System.out.println("Carro disponivel? " + carro1.isDisponivel());
		System.out.println("Devolucao deu certo? " + JWVeiculos.devolver(carro1));
		System.out.println("Carro disponivel? " + carro1.isDisponivel());
		
		
		System.out.println("\nQuero devolver a van com a placa \"" + van1.getPlaca() + "\"!");
		System.out.println("Devolucao deu certo? " + JWVeiculos.devolver(van1));
		
		System.out.println("\nQuero devolver a moto com a placa \"" + moto1.getPlaca() + "\"!");
		System.out.println("Devolucao deu certo? " + JWVeiculos.devolver(moto1));
		
		// Para aumentar a complexidade do sistema e uso dos conceitos de OO,
		//  nas proximas versoes do projeto poderiam ser implementadas as seguintes funcionalidades:
		// Criar um enum para controlar as marcas? -> public enum Marca
		// Metodo pagar -> Classe Locadora
		// Lista de veiculos -> Classe Locadora
		// Metodos de manipulacao dos veiculos. Buscar por placa, tipo, ano, etc. -> Classe Locadora
		// Adicionar um loop com interacao para usar as funcionalidades do sistema. -> Classe Principal
		//  ...
		
	}
}
