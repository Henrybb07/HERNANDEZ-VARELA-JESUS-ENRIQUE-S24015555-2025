import java.util.Scanner;
class Problema13{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("--- RESOLUCIÓN DE ECUACIÓN CUADRATICA --- ");
	System.out.println("Forma: A*X^2 + B*X + C = 0");
	System.out.println("Ingrese el valor de A: ");
	double A = sc.nextDouble();
	System.out.println("Ingrese el valor de B: ");
	double B = sc.nextDouble();
	System.out.println("Ingrese el valor de C: ");
	double C = sc.nextDouble();

	if (A==0) {
		System.out.println("ERROR: A = 0, la ecucación no es cuadrática");
	return;
	}
	double discriminante = Math.pow(B, 2) - (4 * A * C);
	if (discriminante < 0){
	System.out.println("ERROR: La ecuación tiene raíces imaginarias");
	System.out.println("Discriminante: " + discriminante);
	return;
	}
	double raiz1 = (-B + Math.sqrt(discriminante)) / (2*A);
	double raiz2 = (-B - Math.sqrt(discriminante)) /(2*A);
	System.out.println("\t---SOLUCIÓN---");
	System.out.println("Ecuación: "+ A + "X^2 + " + C + " = 0");
	System.out.println("Discriminante: " + discriminante);

	if (raiz1 == raiz2) {
		System.out.println("Raíz unica (doble): X = " + String.format("%.4f", raiz1));
	}
	else {
		System.out.println("Raíz1: X1 = " + String.format("%.4f", raiz1));
		System.out.println("Raíz2: X2 = " + String.format("%.4f", raiz2));
	}
	}
}