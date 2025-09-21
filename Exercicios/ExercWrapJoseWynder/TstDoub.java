// Nome: José Wynder - RA: 2649780;

public class TstDoub {
	
/* i) Classe Double: metodos isInfinite() e toHexString()
 * ii) isInfinite():
 *	Verifica se o valor representa infinito positivo ou negativo.
 *  toHexString():
 *  Converte para um hexadecimal em ponto flutuante.
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Double.html
 */

	public boolean isInfinite() {
	    return Double.isInfinite(1.0/0.0);
	}

	public String toHexString() {
	    return Double.toHexString(1.0);
	}

}
