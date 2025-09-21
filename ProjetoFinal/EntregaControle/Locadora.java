// Nome: José Wynder - RA: 2649780;

public final class Locadora {

	private Locadora() {}
	
	private static final Locadora locadora = new Locadora();
	
	public static Locadora getLocadora() {
		return locadora;
	}
	
	public boolean alugar(Veiculo veiculo) {
		if(!veiculo.isDisponivel()) {
			return false;
		}
		veiculo.setDisponivel(false);
		return true;
	}
	
	public boolean devolver(Veiculo veiculo) {
		if(veiculo.isDisponivel()) {
			return false;
		}
		veiculo.setDisponivel(true);
		return true;
	}
	
	public double calcularValorTotalAluguel(Veiculo veiculo, int dias) {
			return veiculo.getValorDiaria() * dias;
	}
	
	// Possiveis evolucoes:
	// Futuramente criar o metodo "adicionarVeiculo()".
	// Responsavel por adicionar os veiculos na locadora, atraves de um ArrayList.
	// Dessa forma seria possivel retirar o atributo "disponivel" da classe "Veiculo" e passar essa responsabilidade para "Locadora".
}
