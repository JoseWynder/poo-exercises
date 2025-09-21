// Nome: José Wynder - RA: 2649780;

// MOTO E UM TIPO DE VEICULO
// CLASSE FILHA 2/3
public class Moto extends Veiculo implements Calculavel {

	// ATRIBUTOS PRIVATE
	// 2 ATRIBUTOS UNICOS DE MOTO
	private int cilindradas;
	private boolean bagageiro;
	
	// CONSTRUTOR PADRAO INICIALIZANDO OS ATRIBUTOS COM SEUS VALORES PADROES
	public Moto() {
		super();
		cilindradas = 0;
		bagageiro = false;
	}
	
	// PUBLIC
	// SOBRECARGA
	public Moto(String placa, String marca, String modelo, int ano, int quilometragem, Documento documento, int cilindradas, boolean bagageiro) {
		super(placa, marca, modelo, ano, quilometragem, documento);
		this.cilindradas = cilindradas;
		this.bagageiro = bagageiro;
	}
	
	// SOBRESCRITA
	public double calcularDiaria() {
	    double valorBase = 50 + Math.max((getCilindradas() - 50) * (250.0/1950.0), 0);
	    double adicional = hasBagageiro() 
	    		? (getCilindradas() > 500 ? 40 : getCilindradas() > 250 ? 25 : 15) 
	    		: 0;
	    double diaria = valorBase + adicional;
		return Math.min(diaria, 300);
	}

	
	// GETTERS E SETTERS
	
	public int getCilindradas() {
		return cilindradas;
	}
	
	public void setCilindradas(int cilindradas) {
		this.cilindradas = cilindradas;
	}

	public boolean hasBagageiro() {
		return bagageiro;
	}

	public void setBagageiro(boolean bagageiro) {
		this.bagageiro = bagageiro;
	}
}
