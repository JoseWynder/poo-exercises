// Nome: José Wynder - RA: 2649780;

public class TstByte {
	
/* i) Classe Byte: metodos decode() e toUnsignedInt()
 * ii) decode():
 *	Recebe uma String representando um numero decimal, octal ou hexadecimal
 *  e retorna um Byte correspondente.
 *  toUnsignedInt():
 *  Converte um valor byte(8 bits e com sinal) para um int(32 bits e sem sinal).
 * 
 * iii) Referencia: https://docs.oracle.com/javase/8/docs/api/java/lang/Byte.html
 */
	
	public Byte decode() {
		return Byte.decode("0x1F");
	}

	public int toUnsignedInt() {
		byte a = -1;
	    return Byte.toUnsignedInt(a);
	}

}
