package atividade2For.java;
import java.util.Scanner;


public class Questão2 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int i = 1;
		int valor = 0;
		int numNegativos = 0;
		
		for (i = 1 ; i <= 5 ; i++) {
			System.out.println("Digite o " + i + "o valor");
			valor = s.nextInt();
			      if (valor < 0) {
			    	  numNegativos++;
			      }
			
            }
		System.out.println("Quantidade de valores negativos = " + numNegativos);
	}

}
