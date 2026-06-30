package atividade2For.java;
import java.util.Scanner;

public class Questão1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Insira a base:");
		int base = s.nextInt();
		
		for (int n = 1 ; n <= 10 ; n++ ) {
			int resultado = n * base;
			System.out.println(n + "x" + base + "=" + resultado);
		}

	}

}
