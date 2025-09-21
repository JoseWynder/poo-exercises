// Nome: José Wynder - RA: 2649780;

// EXCECAO 2
public class AnoMaxException extends Exception {
	
	private Leitura leitura = Leitura.geraLeitura();
	
	public void impErroAnoMax() {
		System.out.println("\nAno tem que ser menor que 2027!\n");
	}
	
	// TRATANDO
	public Veiculo corVeicAnoMax(Veiculo veic) {
		try {
			veic.setAno(Integer.parseInt(leitura.entDados("Ano de fabricacao: ")));
		} 
		
		catch(AnoMaxException amaxe) {
			amaxe.impErroAnoMax();
			veic = amaxe.corVeicAnoMax(veic);
		} 
		
		catch(AnoMinException amine) {
			amine.impErroAnoMin();
			veic = amine.corVeicAnoMin(veic);
		} 
		
		catch (NumberFormatException nfe) {
			System.out.println("\nO atributo deve conter apenas numeros inteiros e menores ou iguais a 2147483647!\n");
		    veic = corVeicAnoMax(veic);
		}
		
		return veic;
	}
}
