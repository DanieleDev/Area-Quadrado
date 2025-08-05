package quadrado;

import java.util.Scanner;

public class CalculoArea {

	public static void main(String[] args) {
	
	Scanner scan = new Scanner(System.in);
	System.out.println("Infome abaixo a medida do lado do quadrado: ");	
	var lado = scan.nextDouble();
	
	double area = lado * lado;
	System.out.printf("A área é igual a: %s", area);
	
		
	}

}
