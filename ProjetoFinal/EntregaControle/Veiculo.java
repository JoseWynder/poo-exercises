// Nome: José Wynder - RA: 2649780;

public abstract class Veiculo {

	private String placa;
	private String marca;
	private String modelo;
	private int ano;
	private int quilometragem;
	private boolean disponivel;

	public Veiculo() {
		setDisponivel(true);
	}

	public Veiculo(String placa, String marca, String modelo, int ano, int quilometragem) {
		this.placa = placa;
		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
		this.quilometragem = quilometragem;
		setDisponivel(true);
	}

	public abstract double getValorDiaria();

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public int getQuilometragem() {
		return quilometragem;
	}

	public void setQuilometragem(int quilometragem) {
		this.quilometragem = quilometragem;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	public void setDisponivel(boolean alugado) {
		this.disponivel = alugado;
	}

}
