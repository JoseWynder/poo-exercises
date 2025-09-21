// Nome: José Wynder - RA: 2649780;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public final class Leitura {
	
	private static Leitura leitura;
	
	private Leitura() {}

	public static Leitura geraLeitura() {
		if(leitura == null) {
			leitura = new Leitura();
		}
		return leitura;
	}

	public String entDados(String rotulo) {

		System.out.print(rotulo);

		InputStreamReader teclado = new InputStreamReader(System.in);
		BufferedReader buff = new BufferedReader(teclado);

		String ret = "";

		try {
			ret = buff.readLine();
			if(ret == null) {
				ret = "";
			}
		} catch(IOException ioe) {
			System.out.println("\nERRO de sistema: RAM - TECLADO");
		}

		return ret;
	}

}