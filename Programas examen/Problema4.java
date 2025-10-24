import java.util.Scanner;
import java.util.Calendar;
class Problema4{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.print("Ingrese su año de nacimiento: ");
	int añoNacimiento = lector.nextInt();
	int añoActual = Calendar.getInstance().get(Calendar.YEAR);
	int edad = añoActual - añoNacimiento;
	System.out.println("Su edad es: " + edad + " años.");
	}
}
