package atividade2For.java;
import java.util.Scanner;

public class Questao6 {

	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
		
		System.out.println("Escolha um número para fatorá-lo");
		int valor = s.nextInt();
		long fatorial = valor;
		
		for(int i = valor - 1 ; i > 1 ; i--) {
			fatorial = fatorial * i;
			System.out.println(valor + "!= " + fatorial);
		}

	}

}
