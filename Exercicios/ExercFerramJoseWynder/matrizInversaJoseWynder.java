// Nome: José Wynder - RA: 2649780;

import java.util.Scanner;

public class matrizInversaJoseWynder {
	public static void main(String[] args) {

		int rows = 2;
		int cols = 3;
		int[][] matrix = new int[rows][cols];

		Scanner input = new Scanner(System.in);

		System.out.println("\nEntrada de dados: ");
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < cols; j++) {
				System.out.print("matrix[" + i + "][" + j + "] = ");
				matrix[i][j] = input.nextInt();
			}
		}

		input.close();

		System.out.print("\nOrdem inversa:\n");
		for(int i = rows-1; i >= 0; i--) {
			for(int j = cols-1; j >= 0; j--) {
				System.out.println("matrix[" + i + "][" + j + "] == " + matrix[i][j]);
			}
		}

	}
}
