// Nome: José Wynder - RA: 2649780;

import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jose
 */
public final class BancoVeic {
    
    private static BancoVeic bancoVeic;
    
    private List<Carga> veiculosCarga;
    private List<Passeio> veiculosPasseio;

    private BancoVeic() {
        veiculosCarga = new ArrayList<Carga>();
        veiculosPasseio = new ArrayList<Passeio>();
    }
    
    public static BancoVeic getBancoVeic() {
        if(bancoVeic == null) {
            bancoVeic = new BancoVeic();
        }
	return bancoVeic;
    }

    // METODO COM PARAMETRO GENERICO QUE ADICIONA UM VEICULO
    public boolean adicionaVeiculo(Veiculo veiculo) {
        if(consultaVeiculo(veiculo.getPlaca()) == null) {
            if(veiculo instanceof Carga) {
                veiculosCarga.add((Carga) veiculo);
                return true;
            } else if(veiculo instanceof Passeio) {
                veiculosPasseio.add((Passeio) veiculo);
                return true;
            }
        }
        
        return false;
    }

    // CONSULTA PELA PLACA
    public Veiculo consultaVeiculo(String placa) {
        for(Carga c : veiculosCarga) {
            if(c.getPlaca().equalsIgnoreCase(placa)) {
                return c;
            }
        }
        for(Passeio p : veiculosPasseio) {
            if(p.getPlaca().equalsIgnoreCase(placa)) {
                return p;
            }
        }
        
        return null;
    }

    // ALTERA POR VEICULO
    public boolean alteraVeiculo(Veiculo novoVeiculo) {
        Veiculo veiculoExistente = consultaVeiculo(novoVeiculo.getPlaca());
	if (veiculoExistente != null) {
            if(novoVeiculo instanceof Carga) {
                int index = veiculosCarga.indexOf(veiculoExistente);
                veiculosCarga.set(index, (Carga) novoVeiculo);
                return true;
            } else if(novoVeiculo instanceof Passeio) {
                int index = veiculosPasseio.indexOf(veiculoExistente);
                veiculosPasseio.set(index, (Passeio) novoVeiculo);
                return true;
            }
        }
        
        return false;
    }

    // REMOVE PELA PLACA
    public boolean excluiVeiculo(String placa) {
        Veiculo veiculo = consultaVeiculo(placa);
        if (veiculo != null) {
            if(veiculo instanceof Carga) {
                veiculosCarga.remove((Carga) veiculo);
                return true;
            }
            if(veiculo instanceof Passeio) {
                veiculosPasseio.remove((Passeio) veiculo);
                return true;
            }
        }
        
        return false;
    }

    // RETORNA A LISTA DOS VEICULOS DE CARGA
    public List<Carga> getVeiculosCarga() {
        return veiculosCarga;
    }

    // RETORNA A LISTA DOS VEICULOS DE PASSEIO
    public List<Passeio> getVeiculosPasseio() {
        return veiculosPasseio;
    }
}
