// Nome: José Wynder - RA: 2649780;

import java.util.ArrayList;
import java.util.List;

public final class BdVeiculos {

	private static BdVeiculos locadora;

	private List<Veiculo> veiculos;

	private BdVeiculos() {
		veiculos = new ArrayList<>();
	}

	public static BdVeiculos geraLocadora() {
		if (locadora == null) {
			locadora = new BdVeiculos();
		}
		return locadora;
	}

	// ADICIONA UM VEICULO
	public boolean adicionarVeiculo(Veiculo veiculo) {
		if (buscarVeiculo(veiculo.getPlaca()) == null) {
			veiculos.add(veiculo);
			return true;
		}
		return false;
	}
	
	// ALTERA UM VEICULO ESPECIFICO
	public boolean alterarVeiculo(Veiculo novoVeiculo) {
		Veiculo veiculoExistente = buscarVeiculo(novoVeiculo.getPlaca());
		if (veiculoExistente != null) {
			int index = veiculos.indexOf(veiculoExistente);
			veiculos.set(index, novoVeiculo);
			return true;
		}
		return false;
	}
	
	// REMOVE UM VEICULO ESPECIFICO
	public boolean removerVeiculo(String placa) {
		Veiculo veiculo = buscarVeiculo(placa);
		if (veiculo != null) {
			veiculos.remove(veiculo);
			return true;
		}
		return false;
	}

	// RETORNA UM VEICULO ESPECIFICO
	public Veiculo buscarVeiculo(String placa) {
		for (Veiculo v : veiculos) {
			if (v.getPlaca().equalsIgnoreCase(placa)) {
				return v;
			}
		}
		return null;
	}
		
	// RETORNA A LISTA DOS VEICULOS
	public List<Veiculo> consultarVeiculos() {
		return veiculos;
	}
        
}
