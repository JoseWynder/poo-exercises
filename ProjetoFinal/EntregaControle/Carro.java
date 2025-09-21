// Nome: José Wynder - RA: 2649780;

public class Carro extends Veiculo {

	private int volumePortaMalas; // 200 a 700
	private boolean blindado; // Adicional

	public double getValorDiaria() {
		double valorBase = 80 + (volumePortaMalas - 200) * (420.0/500.0); // 80 a 500
		double adicional = isBlindado() ? (valorBase * 0.8) : 0;
		
		return valorBase + adicional;
	}
	
	public int getVolumePortaMalas() {
		return volumePortaMalas;
	}
	
	public void setVolumePortaMalas(int volume) {
		this.volumePortaMalas = volume;
	}

	public boolean isBlindado() {
		return blindado;
	}

	public void setBlindado(boolean blindado) {
		this.blindado = blindado;
	}
}
