// Nome: José Wynder - RA: 2649780;

public class A3JoseWynder {
	public static void main(String[] args) {
		
		if(args.length < 1) {
			System.out.println("Erro na passagem do parametro!");
		} else {
			System.out.println("Meu nome e: " + String.join(" ", args));
		}
	}
}