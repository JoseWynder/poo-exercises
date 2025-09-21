// Nome: José Wynder - RA: 2649780;

import java.util.Scanner;

public class TstWrap {
	public static void main(String[] args) {
		
		System.out.print("""
				\nMenu de opcoes:
				1 - INTEGER
				2 - BOOLEAN
				3 - CHARACTER
				4 - DOUBLE
				5 - BYTE
				6 - SHORT
				7 - FLOAT
				8 - LONG
				0 - SAIR
				""");
		
		var tstInt = new TstInt();
		var tstBool = new TstBool();
		var tstChar = new TstChar();
		var tstDoub = new TstDoub();
		var tstByte = new TstByte();
		var tstShort = new TstShort();
		var tstFloat = new TstFloat();
		var tstLong = new TstLong();
		
		Scanner input = new Scanner(System.in);
		
		boolean controller = true;
		do {
			System.out.print("\nEscolha uma opcao: ");
			switch(input.nextInt()) {
			case 1:
				System.out.println("rotateRight(32, 1) == " + tstInt.rotateRight());
				System.out.println("numberOfLeadingZeros(10) == " + tstInt.numberOfLeadingZeros());
				break;
			case 2:
				System.out.println("compare(false, true) == " + tstBool.compare());
				System.out.println("getBoolean(\"False?\") == " + tstBool.getBoolean());
				break;
			case 3:
				System.out.println("isDigit('7') == " + tstChar.isDigit());
				System.out.println("toTitleCase('a') == " + tstChar.toTitleCase());
				break;
			case 4:
				System.out.println("isInfinite(1.0/0.0) == " + tstDoub.isInfinite());
				System.out.println("toHexString(1.0) == " + tstDoub.toHexString());
				break;	
			case 5:
				System.out.println("decode(\"0x1F\") == " + tstByte.decode());
				System.out.println("toUnsignedInt(-1) == " + tstByte.toUnsignedInt());
				break;
			case 6:
				System.out.println("valueOf(\"123\") == " + tstShort.valueOf());
				System.out.println("parseShort(\"456\") == " + tstShort.parseShort());
				break;
			case 7:
				System.out.println("sum(4.6f, 6.4f) == " + tstFloat.sum());
				System.out.println("isNaN(0.0F/0.0F) == " + tstFloat.isNaN());
				break;
			case 8:
				System.out.println("max(-4L, -5L) == " + tstLong.max());
				System.out.println("bitCount(999L) == " + tstLong.bitCount());
				break;
			case 0:
				System.out.println("Saindo...");
				controller = false;
				break;
			default:
				System.out.println("Entrada incorreta!!!");
				break;
			}
		}while(controller);
		
		input.close();
	}
}
