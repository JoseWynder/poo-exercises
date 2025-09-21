// Nome: José Wynder - RA: 2649780;

public class TstInt {
	
/* i) Classe Integer: metodos rotateRight() e numberOfLeadingZeros()
 * ii) rotateRight():
 *	Faz uma rotaçao de bits para a direita.
 *  numberOfLeadingZeros():
 *  Retorna o numero de zeros a esquerda do valor em binario.
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Integer.html
 */

	public int rotateRight() {
	    return Integer.rotateRight(32, 1);
	}
	
	public int numberOfLeadingZeros() {
	    return Integer.numberOfLeadingZeros(10);
	}
	
}
