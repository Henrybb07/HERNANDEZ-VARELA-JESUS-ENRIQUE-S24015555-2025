import java.util.Scanner;
class Problema16{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\tIngrese un número entero: ");
	int numero= sc.nextInt();

	if (numero % 2== 0 ) {
		System.out.println("Par");
	return;
	} else {
		System.out.println("Non");
	}	
	}
}