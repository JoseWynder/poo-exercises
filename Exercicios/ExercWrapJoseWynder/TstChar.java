// Nome: José Wynder - RA: 2649780;

public class TstChar {
	
/* i) Classe Character: metodos isDigit() e toTitleCase()
 * ii) isDigit():
 *	Verifica se o caractere informado representa um digito decimal.
 *  toTitleCase():
 *  Converte o caractere para a forma title case, usada em letras iniciais de palavras.
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Character.html
 */

	public boolean isDigit() {
	    return Character.isDigit('7');
	}
	
	public char toTitleCase() {
		return Character.toTitleCase('a');
	}
	
}
