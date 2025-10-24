import java.util.Scanner;
class Problema3{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.print ("Ingrese su edad: ");
	int edad = lector.nextInt();
	double pulsaciones = (220 - edad) / 10.0;
	System.out.println("El número de pulsaciones por cada 10 segundos: " + pulsaciones);
	}
}
