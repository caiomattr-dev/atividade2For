package atividade2For.java;
import java.util.Scanner;

public class Questao5 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int primo = 0;
		int valor = 0;
		
		for(int i = 1 ; i <= 5 ; i++) {
			System.out.println("Insira o " + i + "o número");
			valor = s.nextInt();
			//Passo 1: testar
			//Passo 2: contar
			
		}
		//Conta para descobrir se o número é primo (divisível por 1 e ele mesmo), esse for ele confere se os números menores que o valor podem
		//dividir o valor e dar 0, ou seja, ele não é primo
		boolean ehprimo = valor >= 2;
		for(int x = 2 ; x < valor ; x++) {
			if(valor % x ==0) {
				ehprimo = false;
				break;
			}
			if(ehprimo == true) {
				primo++;
			}
		}
		System.out.println("Quantidade de valores primos:" + primo);
		
		
	}

}
