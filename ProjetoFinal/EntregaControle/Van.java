// Nome: José Wynder - RA: 2649780;

public class Van extends Veiculo {

	private int capacidade; // 8 a 25
	private boolean wifi; // Adicional
	
	public double getValorDiaria() {
		double valorBase = 200 + (capacidade - 8) * (1000.0/17.0); // 200 a 1200
		double adicional = hasWifi() ? 60 : 0;
		
		return valorBase + adicional;
	}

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
