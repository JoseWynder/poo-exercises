// Nome: José Wynder - RA: 2649780;

// VAN E UM TIPO DE VEICULO
// CLASSE FILHA 3/3
public class Van extends Veiculo implements Calculavel {

	// ATRIBUTOS PRIVATE
	// 2 ATRIBUTOS UNICOS DE VAN
	private int capacidade;
	private boolean wifi;
	
	// CONSTRUTOR PADRAO INICIALIZANDO OS ATRIBUTOS COM SEUS VALORES PADROES
	public Van() {
		super();
		capacidade = 0;
		wifi = false;
	}
	
	// PUBLIC
	// SOBRECARGA
	public Van(String placa, String marca, String modelo, int ano, int quilometragem, Documento documento, int capacidade, boolean wifi) {
		super(placa, marca, modelo, ano, quilometragem, documento);
		this.capacidade = capacidade;
		this.wifi = wifi;
	}
	
	// SOBRESCRITA
	public double calcularDiaria() {
		double valorBase = 200 + Math.max((getCapacidade() - 8) * (1000.0/17.0), 0);
		double adicional = hasWifi() ? 60 : 0;
		double diaria = valorBase + adicional;
		return Math.min(diaria, 1200);
	}


	// GETTERS E SETTERS
	
	public int getCapacidade() {
		return capacidade;
	}
	
	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}

	public boolean hasWifi() {
		return wifi;
	}

	public void setWifi(boolean wifi) {
		this.wifi = wifi;
	}
}
