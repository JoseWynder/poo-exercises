// Nome: José Wynder - RA: 2649780;

// EXCECAO 1
public class AnoMinException extends Exception {
	
	private Leitura leitura = Leitura.geraLeitura();
	
	public void impErroAnoMin() {
		System.out.println("\nAno tem que ser maior que 1885!\n");
	}
	
	// TRATANDO
	public Veiculo corVeicAnoMin(Veiculo veic) {
		try {
			veic.setAno(Integer.parseInt(leitura.entDados("Ano de fabricacao: ")));
		} 
		
		catch(AnoMinException amine) {
			amine.impErroAnoMin();
			veic = amine.corVeicAnoMin(veic);
		} 
		
		catch(AnoMaxException amaxe) {
			amaxe.impErroAnoMax();
			veic = amaxe.corVeicAnoMax(veic);
		} 
		
		catch (NumberFormatException nfe) {
			System.out.println("\nO atributo deve conter apenas numeros inteiros e menores ou iguais a 2147483647!\n");
		    veic = corVeicAnoMin(veic);
		}
		
		return veic;
	}
}
