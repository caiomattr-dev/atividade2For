package atividade2For.java;
import java.util.Scanner;
import java.text.DecimalFormat;


public class Questao7 {

	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("##0.0");
		
		double percPositivo = 0;
		double percNegativo = 0;
		
		int contPos = 0;
		int contNeg = 0;
		
		for(int i = 1; i <= 10; i++) {
			System.out.println("Informe um valor inteiro positivo");
			int valor = s.nextInt();
			
			if (valor > 0)
				contPos++;
			else 
				if (valor < 0)
					contNeg++;
		}
		
		System.out.println("Percentual de negativos: " + df.format((contNeg/10) * 100));
		System.out.println("Percentual de negativos: " + df.format((contPos/10) * 100));
		
		

	}

}
