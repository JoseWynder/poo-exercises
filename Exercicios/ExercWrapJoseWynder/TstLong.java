// Nome: José Wynder - RA: 2649780;

public class TstLong {
	
/* i) Classe Long: metodos max() e bitCount()
 * ii) max():
 *	Retorna o maior entre dois numeros long.
 *  bitCount():
 *  Retorna o numero de bits 1 na representacao binaria do valor.
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Long.html
 */
	
	public long max() {
		return Long.max(-4L, -5L);
	}

	public int bitCount() {
	    return Long.bitCount(999L);
	}

}
