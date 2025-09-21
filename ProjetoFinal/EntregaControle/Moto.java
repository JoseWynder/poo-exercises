// Nome: José Wynder - RA: 2649780;

public class Moto extends Veiculo {

	private int cilindradas; // 50 a 2000
	private boolean bagageiro; // Adicional
	
	public double getValorDiaria() {
		double valorBase = 50 + (cilindradas - 50) * (250.0/1950.0); // 50 a 300
		double adicional = 0;
		
		if(hasBagageiro()) {
			int cilindradas = getCilindradas();
			
			adicional = (cilindradas > 500) ? 40 :
				(cilindradas > 250) ? 25 : 15;
		}
		
		return valorBase + adicional;
	}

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
