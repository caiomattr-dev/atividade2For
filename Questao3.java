package atividade2For.java;
import java.util.Scanner;


public class Questao3 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int i = 0;
		
		for(i = 1 ; i <= 10 ; i++) {
			System.out.println("Insira o " + i + "o valor");
			int valor = s.nextInt();
			valor++;
		}
	}
}
