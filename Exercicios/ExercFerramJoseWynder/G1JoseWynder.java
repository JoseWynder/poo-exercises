// Nome: José Wynder - RA: 2649780;

import java.util.Scanner;

public class G1JoseWynder {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Valor \'a\': ");
		String aString = input.nextLine();
		double a = Double.parseDouble(aString);
		System.out.print("Valor \'b\': ");
		String bString = input.nextLine();
		double b = Double.parseDouble(bString);

		System.out.print("""
				\nMenu de Opcoes:
				1 - Somar (a + b)
				2 - Subtrair (a - b)
				3 - Multiplicar (a * b)
				4 - Dividir (a / b)
				""");
		
		String operator = "";
		Double result = null;
		
		System.out.print("Escolha uma opcao: ");
		switch(input.nextInt()) {
		case 1:
			result = a + b;
			operator = "+";
			break;
		case 2:
			result = a - b;
			operator = "-";
			break;
		case 3:
			result = a * b;
			operator = "*";
			break;
		case 4:
			if(b == 0) {
				System.out.println("\nProibido divisao por 0!!!");
			} else {
				result = a / b;
				operator = "/";
			}
			break;	
		default:
			System.out.println("\nSua escolha esta fora do limite!!!");
			break;
		}
		
		if(!operator.isEmpty() && result != null) {
			System.out.println("\nO resultado de ("+a+" "+operator+" "+b+") e: " + result);
		}
		
		input.close();
	}
}
