// Nome: José Wynder - RA: 2649780;

public class Documento {

	// ATRIBUTOS PRIVATE
	private String orgaoEmissor;
	private String chassi;
	
	// CONSTRUTOR PADRAO INICIALIZANDO OS ATRIBUTOS COM SEUS VALORES PADROES
	public Documento() {
		orgaoEmissor = "";
		chassi = "";
	}
	
	// SOBRECARGA
	public Documento(String orgaoEmissor, String chassi) {
		this.orgaoEmissor = orgaoEmissor;
		this.chassi = chassi;
	}
	
	// GETTERS AND SETTERS
	
	public String getOrgaoEmissor() {
		return orgaoEmissor;
	}
	
	public void setOrgaoEmissor(String orgaoEmissor) {
		this.orgaoEmissor = orgaoEmissor;
	}
	
	public String getChassi() {
		return chassi;
	}
	
	public void setChassi(String chassi) {
		this.chassi = chassi;
	}
	
}
