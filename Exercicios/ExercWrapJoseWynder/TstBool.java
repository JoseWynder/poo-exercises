// Nome: José Wynder - RA: 2649780;

public class TstBool {
	
/* i) Classe Boolean: metodos compare() e getBoolean()
 * ii) compare(): 
 * 	Compara dois valores boolean e retorna int.
 * 	0 para a == b, negativo para (!a && b) e positivo para (b && !a).
 * 	getBoolean():
 * 	Recebe uma String e retorna boolean.
 *  So retorna true se tiver uma propriedade do sistema mapeada para a String true.
 *  
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Boolean.html
 */
	
	public int compare() {
		return Boolean.compare(false, true);
	}
	
	public boolean getBoolean() {
		System.setProperty("False?", "true");
	    return Boolean.getBoolean("False?");
	}
	
}
