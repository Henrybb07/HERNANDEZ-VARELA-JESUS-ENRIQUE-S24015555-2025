import java.util.Scanner;
class Problema2{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.print("Ingrese la longitud que desea convertir en metro: ");
	double M = lector.nextDouble();
	double pies = M * 3.28084;
	double pul = M * 39.3701;
	System.out.println("=== " + M + " Metros equivalen a: ===");
	System.out.println(pies + " Pies");
	System.out.println(pul + " Pulgadas");
	}
}
