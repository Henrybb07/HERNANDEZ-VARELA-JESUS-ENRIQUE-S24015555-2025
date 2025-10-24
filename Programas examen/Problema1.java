import java.util.Scanner;
class Problema1{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.println("===Ingresa el radio del circulo. ===");
	double R = lector.nextDouble();
	double l = 2 * Math.PI * R;
	double a = Math.pow(R, 2);
	System.out.println("Longitud de la circunferencia: " + l);
	System.out.println("area de la circunferencia: " + a);
	}
}
