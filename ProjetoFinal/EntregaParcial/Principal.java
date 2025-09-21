// Nome: José Wynder - RA: 2649780;

// CLASSE MAIN NOMEADA COMO "PRINCIPAL"
public class Principal {
	public static void main(String[] args) {
		Leitura leitura = Leitura.geraLeitura();
		
		Carro carro;
		Moto moto;
		Van van;
		
		do {
			// MENU DE OPCAO
			imprimirMenu();
			
			// SWITCH CASE & ENTRADA DE DADOS
			switch(leitura.entDados("Digite uma opcao: ").trim()) {
				case "1":
					carro = cadastrarCarro(leitura);
					imprimirCarro(carro);
					break;
				case "2":
					moto = cadastrarMoto(leitura);
					imprimirMoto(moto);
					break;
				case "3":
					van = cadastrarVan(leitura);
					imprimirVan(van);
					break;
				case "0":
					System.out.println("\nSaindo...");
					System.exit(0);
					break;
				default:
					System.out.println("\nEntrada incorreta!");
					break;
			}
			
			System.out.println("\n PRESSIONE QUALQUER TECLA PARA CONTINUAR...");
			leitura.entDados("");
			
		}while(true);
	}
	
	private static Carro cadastrarCarro(Leitura leitura) {
		
		Carro carro = new Carro();
		
		System.out.println("\nCADASTRO DE CARRO ->");
		// USO DOS METODOS SETTERS
		carro.setPlaca(leitura.entDados("Placa: "));
		carro.setMarca(leitura.entDados("Marca: "));
		carro.setModelo(leitura.entDados("Modelo: "));
		
		// Do while auxiliar.
		// Coloquei para que ao entrar no NumberFormatException o usuario possa preencher o campo outra vez.
		// Sem ele o tratamento de excecao ainda ocorre.
		do {
			
			try {
				carro.setQuilometragem(Integer.parseInt(leitura.entDados("Quilometragem: ")));
				carro.setVolumePortaMalas(Integer.parseInt(leitura.entDados("Volume do porta malas: ")));
				carro.setAno(Integer.parseInt(leitura.entDados("Ano de fabricacao: ")));
				break;
			}
			
			catch(AnoMinException amine) {
				amine.impErroAnoMin();
				carro = (Carro) amine.corVeicAnoMin(carro);
				break;
			}
			
			catch(AnoMaxException amaxe) {
				amaxe.impErroAnoMax();
				carro = (Carro) amaxe.corVeicAnoMax(carro);
				break;
			}
			
			catch (NumberFormatException nfe) {
				System.out.println("\nO atributo deve conter apenas numeros inteiros e menores ou iguais a 2147483647!\n");
			}
			
		} while(true);
		
		carro.setBlindado(Boolean.parseBoolean(leitura.entDados("Eh blindado? (Apenas true para SIM! \nQualquer outras coisas para NAO!) -> ")));
		System.out.println("\nDOCUMENTO DO CARRO ->");
		// REFLEXIVIDADE
		carro.getDocumento().setOrgaoEmissor(leitura.entDados("Orgao Emissor: "));
		carro.getDocumento().setChassi(leitura.entDados("Numero do Chassi: "));
		
		return carro;
	}
	
	private static Moto cadastrarMoto(Leitura leitura) {
		
		Moto moto = new Moto();
		
		System.out.println("\nCADASTRO DE MOTO -> ");
		// USO DOS METODOS SETTERS
		moto.setPlaca(leitura.entDados("Placa: "));
		moto.setMarca(leitura.entDados("Marca: "));
		moto.setModelo(leitura.entDados("Modelo: "));
		
		do {
			
			try {
				moto.setQuilometragem(Integer.parseInt(leitura.entDados("Quilometragem: ")));
				moto.setCilindradas(Integer.parseInt(leitura.entDados("Cilindradas: ")));
				moto.setAno(Integer.parseInt(leitura.entDados("Ano de fabricacao: ")));
				break;
			}
			
			catch(AnoMinException amine) {
				amine.impErroAnoMin();
				moto = (Moto) amine.corVeicAnoMin(moto);
				break;
			}
			
			catch(AnoMaxException amaxe) {
				amaxe.impErroAnoMax();
				moto = (Moto) amaxe.corVeicAnoMax(moto);
				break;
			}
			
			catch (NumberFormatException nfe) {
				System.out.println("\nO atributo deve conter apenas numeros inteiros e menores ou iguais a 2147483647!\n");
			}
			
		} while(true);
		
		moto.setBagageiro(Boolean.parseBoolean(leitura.entDados("Tem bagageiro? (true para SIM! \nOutras coisas para NAO!) -> ")));
		System.out.println("\nDOCUMENTO DA MOTO ->");
		// REFLEXIVIDADE
		moto.getDocumento().setOrgaoEmissor(leitura.entDados("Orgao Emissor: "));
		moto.getDocumento().setChassi(leitura.entDados("Numero do Chassi: "));
		
		return moto;
	}

	private static Van cadastrarVan(Leitura leitura) {
		
		Van van = new Van();
		
		System.out.println("\nCADASTRO DE VAN -> ");
		// USO DOS METODOS SETTERS
		van.setPlaca(leitura.entDados("Placa: "));
		van.setMarca(leitura.entDados("Marca: "));
		van.setModelo(leitura.entDados("Modelo: "));
		
		do {
			
			try {
				van.setQuilometragem(Integer.parseInt(leitura.entDados("Quilometragem: ")));
				van.setCapacidade(Integer.parseInt(leitura.entDados("Capacidade: ")));
				van.setAno(Integer.parseInt(leitura.entDados("Ano de fabricacao: ")));
				break;
			}
			
			catch(AnoMinException amine) {
				amine.impErroAnoMin();
				van = (Van) amine.corVeicAnoMin(van);
				break;
			}
			
			catch(AnoMaxException amaxe) {
				amaxe.impErroAnoMax();
				van = (Van) amaxe.corVeicAnoMax(van);
				break;
			}
			
			catch (NumberFormatException nfe) {
				System.out.println("\nO atributo deve conter apenas numeros inteiros e menores ou iguais a 2147483647!\n");
			}
			
		} while(true);
		
		van.setWifi(Boolean.parseBoolean(leitura.entDados("Tem wifi? (true para SIM! \nOutras coisas para NAO!) -> ")));
		System.out.println("\nDOCUMENTO DA VAN ->");
		// REFLEXIVIDADE
		van.getDocumento().setOrgaoEmissor(leitura.entDados("Orgao Emissor: "));
		van.getDocumento().setChassi(leitura.entDados("Numero do Chassi: "));
		
		return van;
	}
	
	private static void imprimirCarro(Carro carro) {
		System.out.println("\n-----------------------------------------------------------");
		System.out.println("\n --- DADOS DO CARRO --- \n");
		// USO DOS METODOS GETTERS
		System.out.println("Placa: " + carro.getPlaca());
		System.out.println("Marca: " + carro.getMarca());
		System.out.println("Modelo: " + carro.getModelo());
		System.out.println("Quilometragem: " + carro.getQuilometragem());
		System.out.println("Volume do porta malas: " + carro.getVolumePortaMalas());
		System.out.println("Ano de fabricacao: " + carro.getAno());
		System.out.println("Eh blindado? " + carro.isBlindado());
		System.out.println("\n --- DOCUMENTO DO CARRO --- \n");
		// REFLEXIVIDADE
		System.out.println("Orgao Emissor: " + carro.getDocumento().getOrgaoEmissor());
		System.out.println("Numero do Chassi: " + carro.getDocumento().getChassi());
		
		System.out.println("\n --- METODO DA INTERFACE --- \n");
		System.out.println("Valor da diaria: " + carro.calcularDiaria());
		System.out.println("\n-----------------------------------------------------------");
	}
	
	private static void imprimirMoto(Moto moto) {
		System.out.println("\n-----------------------------------------------------------");
		System.out.println("\n --- DADOS DA MOTO --- \n");
		// USO DOS METODOS GETTERS
		System.out.println("Placa: " + moto.getPlaca());
		System.out.println("Marca: " + moto.getMarca());
		System.out.println("Modelo: " + moto.getModelo());
		System.out.println("Quilometragem: " + moto.getQuilometragem());
		System.out.println("Cilindradas: " + moto.getCilindradas());
		System.out.println("Ano de fabricacao: " + moto.getAno());
		System.out.println("Tem bagageiro? " + moto.hasBagageiro());
		System.out.println("\n --- DOCUMENTO DA MOTO --- \n");
		// REFLEXIVIDADE
		System.out.println("Orgao Emissor: " + moto.getDocumento().getOrgaoEmissor());
		System.out.println("Numero do Chassi: " + moto.getDocumento().getChassi());
		
		System.out.println("\n --- METODO DA INTERFACE --- \n");
		System.out.println("Valor da diaria: " + moto.calcularDiaria());
		System.out.println("\n-----------------------------------------------------------");
	}

	private static void imprimirVan(Van van) {
		System.out.println("\n-----------------------------------------------------------");
		System.out.println("\n --- DADOS DA VAN --- \n");
		// USO DOS METODOS GETTERS
		System.out.println("Placa: " + van.getPlaca());
		System.out.println("Marca: " + van.getMarca());
		System.out.println("Modelo: " + van.getModelo());
		System.out.println("Quilometragem: " + van.getQuilometragem());
		System.out.println("Capacidade: " + van.getCapacidade());
		System.out.println("Ano de fabricacao: " + van.getAno());
		System.out.println("Tem wifi? " + van.hasWifi());
		System.out.println("\n --- DOCUMENTO DA VAN --- \n");
		// REFLEXIVIDADE
		System.out.println("Orgao Emissor: " + van.getDocumento().getOrgaoEmissor());
		System.out.println("Numero do Chassi: " + van.getDocumento().getChassi());
		
		System.out.println("\n --- METODO DA INTERFACE --- \n");
		System.out.println("Valor da diaria: " + van.calcularDiaria());
		System.out.println("\n-----------------------------------------------------------");
	}
	
	private static void imprimirMenu() {
		System.out.println("""
					+-----------------------------------+
					|             JWVeiculos            |
					+-----------------+-----------------+
					|      OPCOES     |      ACOES      |
					+-----------------+-----------------+
					| 1               | Adicionar Carro |
					+-----------------+-----------------+
					| 2               | Adicionar Moto  |
					+-----------------+-----------------+
					| 3               | Adicionar Van   |
					+-----------------+-----------------+
					| 0               | Sair            |
					+-----------------------------------+
				""");
	}
}

