// Nome: José Wynder Alves Hernandes - RA: 2649780;

import java.util.Scanner;

public class VetorInversoJoseWynderAlvesHernandes {
	public static void main(String[] args) {
		
		int size = 5;
		int integers[] = new int[size];
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("\nEntrada de dados: ");
		for(int i = 0; i < size; i++) {
			System.out.print("integers[" + i + "] = ");
			integers[i] = input.nextInt();
		}
		
		input.close();
		
		System.out.print("\nOrdem inversa:\n");
		for(int i = size-1; i >= 0; i--) {
			System.out.println("integers[" + i + "] == " + integers[i]);
		}
		
	}
}
