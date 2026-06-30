package atividade2For.java;
import java.util.Scanner;
import java.text.DecimalFormat;

public class Questao8 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("##0.0");
		
		int contBom = 0;
		int contExem = 0;
		
		for (int i = 1; i <= 5; i++) {
			String msg = "";
			int conta10 = 0;
			double sm = 0;
			double ma = 0; //media anual
			
			for(int x = 1; i <= 4; i++) {
				System.out.println("Informe a média do bimestre " + x);
				double md = s.nextDouble();
				sm = sm + md;
				if (md >= 10)
					conta10++;
				msg = msg + " " + x;
				
			}
			ma = sm / 4;
			System.out.println("A média anual do aluno é: " + ma);
			
			if (ma >= 7 && ma <=7.9) {
				System.out.println("Honras pelo bom aproveitamento");
			    contBom++; 
			}
			else
				if(ma >= 8.0 && ma <= 8.9)
					System.out.println("Honras pelo ótimo aproveitamento");
				else
					if (ma >= 9.0 && ma <= 10.0) {
						if (conta10 >= 2) {
							System.out.println("Aluno exemplar!");
							System.out.println("Bimestres com media 10 ");
						    contExem++;
						}
						else 
							System.out.println("Honras pelo excelente aproveitamento");
					
		}
	}
		System.out.println("Quant. honras pelo bom aproveitamento: " + contBom);
		double perc = ((double)contExem/5) * 100;
		System.out.println("Perc. exemplares:" + df.format(perc) + "%");

}
}