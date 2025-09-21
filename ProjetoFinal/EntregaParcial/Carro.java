// Nome: José Wynder - RA: 2649780;

// CARRO E UM TIPO DE VEICULO
// CLASSE FILHA 1/3
public class Carro extends Veiculo implements Calculavel {

	// ATRIBUTOS PRIVATE
	// 2 ATRIBUTOS UNICOS DE CARRO
	private int volumePortaMalas;
	private boolean blindado;
	
	// CONSTRUTOR PADRAO INICIALIZANDO OS ATRIBUTOS COM SEUS VALORES PADROES
	public Carro() {
		super();
		volumePortaMalas = 0;
		blindado = false;
	}
	
	// SOBRECARGA
	public Carro(String placa, String marca, String modelo, int ano, int quilometragem, Documento documento, int volumePortaMalas, boolean blindado) {
		super(placa, marca, modelo, ano, quilometragem, documento);
		this.volumePortaMalas = volumePortaMalas;
		this.blindado = blindado;
	}

	// PUBLIC
	// SOBRESCRITA
	public double calcularDiaria() {
	    double valorBase = 80 + Math.max((getVolumePortaMalas() - 200) * (420.0/500.0), 0);
	    double adicional = isBlindado() ? (valorBase * 0.8) : 0;
	    double diaria = valorBase + adicional;
		return Math.min(diaria, 500);
	}

	
	// GETTERS E SETTERS
	
	public int getVolumePortaMalas() {
		return volumePortaMalas;
	}
	
	public void setVolumePortaMalas(int volumePortaMalas) {
		this.volumePortaMalas = volumePortaMalas;
	}

	public boolean isBlindado() {
		return blindado;
	}

	public void setBlindado(boolean blindado) {
		this.blindado = blindado;
	}
}
