// Nome: José Wynder - RA: 2649780;

public class TstVeic {
	public static void main(String[] args) {
		
		Leitura l = Leitura.getLeitura();
		
		System.out.println("--- CADASTRO DE VEICULOS --- ");
		
		// Cadastro veiculo de passeio.
		Passeio passeio = new Passeio();
		System.out.println("\nCadastro Veiculo de Passeio - > \n");
		
		passeio.setPlaca(l.entDados("Placa: "));
		passeio.setMarca(l.entDados("Marca: "));
		passeio.setModelo(l.entDados("Modelo: "));
		passeio.setCor(l.entDados("Cor: "));
		passeio.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas: ")));
		passeio.setVelocMax(Integer.parseInt(l.entDados("Velocidade maxima: ")));
		
		System.out.println("\nInformacoes do motor -> ");
		passeio.getMotor().setQtdPistoes(Integer.parseInt(l.entDados("Quantidade de pistoes: ")));
		passeio.getMotor().setPotencia(Integer.parseInt(l.entDados("Potencia: ")));
		
		passeio.setDataCadastro(l.entDados("\nData de Cadastro: "));
		passeio.setQtdePassageiro(Integer.parseInt(l.entDados("Quantidade de passageiros: ")));
		
		
		// Cadastro veiculo de carga.
		Carga carga = new Carga();
		System.out.println("\nCadastro Veiculo de Carga - > \n");
		
		carga.setPlaca(l.entDados("Placa: "));
		carga.setMarca(l.entDados("Marca: "));
		carga.setModelo(l.entDados("Modelo: "));
		carga.setCor(l.entDados("Cor: "));
		carga.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas: ")));
		carga.setVelocMax(Integer.parseInt(l.entDados("Velocidade maxima: ")));
		
		System.out.println("\nInformacoes do motor -> ");
		carga.getMotor().setQtdPistoes(Integer.parseInt(l.entDados("Quantidade de pistoes: ")));
		carga.getMotor().setPotencia(Integer.parseInt(l.entDados("Potencia: ")));
		
		carga.setDataCadastro(l.entDados("\nData de Cadastro: "));
		carga.setTara(Integer.parseInt(l.entDados("Tara: ")));
		carga.setCargaMax(Integer.parseInt(l.entDados("Carga maxima: ")));
		
		
		System.out.println("\n-------- INFORMACOES CADASTRADAS --------");
		
		// Impressao veiculo de passeio.
		System.out.println("\nImpressao Veiculo de Passeio - > \n");
		
		System.out.println(" Placa = " + passeio.getPlaca());
		System.out.println(" Marca = " + passeio.getMarca());
		System.out.println(" Modelo = " + passeio.getModelo());
		System.out.println(" Cor = " + passeio.getCor());
		System.out.println(" Quantidade de Rodas = " + passeio.getQtdRodas());
		System.out.println(" Velocidade maxima em M/h = " + passeio.calcVel());
		
		System.out.println("\nInformacoes do motor -> ");
		System.out.println(" Quantidade de pistoes = " + passeio.getMotor().getQtdPistoes());
		System.out.println(" Potencia = " + passeio.getMotor().getPotencia());	
		
		System.out.println(" Quantidade de Passageiros = " + passeio.getQtdePassageiro());
		System.out.println(" Data de Cadastro =  " + passeio.getDataCadastro());
		
		System.out.println(" Soma quantidade de letras das strings =  " + passeio.calcular());
		
		// Impressao veiculo de carga.
		System.out.println("\nImpressao Veiculo de Carga - > \n");
		
		System.out.println(" Placa = " + carga.getPlaca());
		System.out.println(" Marca = " + carga.getMarca());
		System.out.println(" Modelo = " + carga.getModelo());
		System.out.println(" Cor = " + carga.getCor());
		System.out.println(" Quantidade de Rodas = " + carga.getQtdRodas());
		System.out.println(" Velocidade maxima em Cm/h = " + carga.calcVel());
		
		System.out.println("\nInformacoes do motor -> ");
		System.out.println(" Quantidade de pistoes = " + carga.getMotor().getQtdPistoes());
		System.out.println(" Potencia = " + carga.getMotor().getPotencia());
		
		System.out.println(" Data de Cadastro = " + carga.getDataCadastro());
		System.out.println(" Tara = " + carga.getTara());
		System.out.println(" Carga maxima = " + carga.getCargaMax());
		
		System.out.println(" Soma dos inteiros =  " + carga.calcular());
		
	}
}
