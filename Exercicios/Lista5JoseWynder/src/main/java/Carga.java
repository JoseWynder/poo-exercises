// Nome: José Wynder - RA: 2649780;

public final class Carga extends Veiculo implements Calc {
	
	private int tara;
	private int cargaMax;

	public Carga() {
		super();
		tara = 0;
		cargaMax = 0;
	}

	public Carga(String placa, String marca, String modelo, String cor, int qtdRodas, int velocMax, Motor motor, String dataCadastro, int tara, int cargaMax) {
		super(placa, marca, modelo, cor, qtdRodas, velocMax, motor, dataCadastro);
		this.tara = tara;
		this.cargaMax = cargaMax;
	}

	public final int calcVel() {
		return (100000 * getVelocMax());
	}

	public final int calcular() {
		return (getQtdRodas() + getVelocMax() + getTara() + getCargaMax() + getMotor().getQtdPistoes() + getMotor().getPotencia());
	}

	public final int getTara() {
		return tara;
	}

	public final int getCargaMax() {
		return cargaMax;
	}

	public final void setTara(int tara) {
		this.tara = tara;
	}

	public final void setCargaMax(int cargaMax) {
		this.cargaMax = cargaMax;
	}
}
