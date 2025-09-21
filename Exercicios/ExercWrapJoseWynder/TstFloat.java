// Nome: José Wynder - RA: 2649780;

public class TstFloat {
	
/* i) Classe Float: metodos sum() e isNaN()
 * ii) sum():
 *	Retorna a soma de dois valores de ponto flutuante.
 *  isNaN():
 *  Verifica se o valor e NaN(Not a Number).
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Float.html
 */
	
	public float sum() {
		return Float.sum(4.6f, 6.4f);
	}

	public boolean isNaN() {
	    return Float.isNaN(0.0F/0.0F);
	}

}
