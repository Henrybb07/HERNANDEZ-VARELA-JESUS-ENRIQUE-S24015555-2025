import java.util.Scanner;
class Problema20{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("\tIngrese el total de compra: $");
	double totalCompra= sc.nextDouble();

	System.out.println("\tIngrese un número al azar del 1 al 100");
	int numazar= sc.nextInt();
	
	double Descuento = 0;
	double PorcentajeD = 0;
	double descuento= 0;
	if (numazar < 74) {
		PorcentajeD = 0.15;
		descuento = totalCompra * PorcentajeD;
	} else {
		PorcentajeD = 0.20;
		descuento = totalCompra * PorcentajeD;
	}


	double Total = totalCompra - descuento;

	System.out.println("\t---RESULTADOS---");
	System.out.println("Total de la compra: $" + String.format("%,.2f", totalCompra));
	System.out.println("Número azar: " + numazar);
	System.out.println("% Del descuento aplicado: " + String.format("%,.2f", PorcentajeD) + "%");
	System.out.println("Descuento aplicado: $" + String.format("%,.2f", descuento));
	System.out.println("Total a pagar: $" + String.format("%,.2f", Total));
	}
}