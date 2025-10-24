import java.util.Scanner;
class Problema5{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.print("Ingrese la temperatura en °c: ");
	double celsius = lector.nextDouble();
	double f = (celsius * 9/5) + 32;
	double kelvin = celsius + 273.15;
	System.out.println("Temperatura en Fahrenheit: " + f);
	System.out.println("Temperatura en Kelvin: "+ kelvin);
	}
}
