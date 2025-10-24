import java.util.Scanner;
class Problema8{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("Ingrese el capital a invertir: $");
	double capital = sc.nextDouble();
	
	double ganancia = capital * 0.02;
	double totalFinal = capital + ganancia;

	System.out.println("\t---RESULTADOS DE LA INVERSION---");
	System.out.println("Capital invertido: $" + capital);
	System.out.println("Tasa de interés: 2%");
	System.out.println("Total final: $" + String.format("%.2f", totalFinal));
	}
}
