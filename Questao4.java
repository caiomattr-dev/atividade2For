package atividade2For.java;
import java.util.Scanner;


public class Questao4 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int i = 0;
		int valor;
		int soma = 0;
		int maiorValor = Integer.MIN_VALUE;
		int menorValor = Integer.MAX_VALUE;
		double media;
		
		
		for(i = 1 ; i <= 10 ; i++) {
			System.out.println("Insira o " + i + "o número");
			valor = s.nextInt();
			soma = soma + valor;
			
			if(valor > maiorValor)
				maiorValor = valor;
			
			if(valor < menorValor)
				menorValor = valor;
		}
		media = (soma) / 10;
		System.out.println("A média é: " + media);
		
		System.out.println("O maior valor é:" + maiorValor);
		System.out.println("O menor valor é:" + menorValor);
		
		
		

	}

}
