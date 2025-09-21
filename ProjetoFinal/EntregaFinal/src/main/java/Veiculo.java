// Nome: José Wynder - RA: 2649780;

// CLASSE MAE
// AS CLASSES FILHAS SAO CARRO, MOTO E VAN
public abstract class Veiculo {

	// ATRIBUTOS PRIVATE
	private String placa;
	private String marca;
	private String modelo;
	private int ano;
	private int quilometragem;
	// REFLEXIVIDADE
	private Documento documento;

	// CONSTRUTOR PADRAO INICIALIZANDO OS ATRIBUTOS COM SEUS VALORES PADROES
	public Veiculo() {
		placa = "";
		marca = "";
		modelo = "";
		ano = 0;
		quilometragem = 0;
		documento = new Documento();
	}

	// PUBLIC
	// SOBRECARGA
	public Veiculo(String placa, String marca, String modelo, int ano, int quilometragem, Documento documento) {
		this.placa = placa;
		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
		this.quilometragem = quilometragem;
		this.documento = documento;
	}

	
	// GETTERS E SETTERS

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

	public void setAno(int ano) throws AnoMaxException, AnoMinException {
		if(ano > 2026) {
			throw new AnoMaxException();
		} else if(ano < 1886) {
			throw new AnoMinException();
		} else {
			this.ano = ano;
		}
	}

	public int getQuilometragem() {
		return quilometragem;
	}

	public void setQuilometragem(int quilometragem) {
		this.quilometragem = quilometragem;
	}

	public Documento getDocumento() {
		return documento;
	}

	public void setDocumento(Documento documento) {
		this.documento = documento;
	}

}
