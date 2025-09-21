// Nome: José Wynder - RA: 2649780;

import java.util.ArrayList;
import java.util.Scanner;

public class ContLetJoseWynder {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Digite uma frase: ");
		String phrase = input.nextLine().toLowerCase();
		System.out.print("Digite um caracter: ");
		String character = input.nextLine().toLowerCase();

		if(character.length() != 1) {
			System.out.println("\nDigite apenas um caracter!!!");
		} else {
			ArrayList<Integer> positions = new ArrayList<>();
			int occurrences = 0;
			int phraseLength = phrase.length();
			char charToFind = character.charAt(0);

			for(int i = 0; i < phraseLength; i++) {
				if (phrase.charAt(i) == charToFind) {
					occurrences++;
					positions.add(i);
				}
			}

			if(occurrences > 0) {
				System.out.println("\nO caracter '" + charToFind + "' aparece " + occurrences + " vezes!");
				System.out.println("Nos indices: " + positions);
			} else {
				System.out.println("\nO caracter '" + charToFind + "' nao esta presente!");
			}
		}

		input.close();
	}
}