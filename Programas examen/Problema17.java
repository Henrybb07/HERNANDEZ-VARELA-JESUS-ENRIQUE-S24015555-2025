import java.util.Scanner;
class Problema17{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\tIngrese un número entero: ");
	int numero= sc.nextInt();

	if (numero < 2 ) {
		System.out.println("No es primo");
	return;
	}
	boolean esPrimo = true;
	int divisor = 2;
	while (divisor <= Math.sqrt(numero)) {
		if (numero % divisor == 0) {
			esPrimo = false;
			break;
		}
		divisor++;
	}
	if (esPrimo) {
		System.out.println("Es Primo");
	}
	else
		System.out.println("No es primo");
	}
}