import java.util.Scanner;
class Problema19{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("\tIngrese el monto total del presupuesto anual: $");
	double presupuestoTotal= sc.nextDouble();
	double costo = 0;
	
	double PorcentajeG = 0.40;
	double PorcentajeT= 0.30;
	double PorcentajeP = 0.30;

	double Ginecologia = presupuestoTotal * PorcentajeG;
	double Traumatologia=presupuestoTotal * PorcentajeT ;
	double Pedriatria = presupuestoTotal * PorcentajeP;

	double sumatotal = Ginecologia + Traumatologia + Pedriatria;

	System.out.println("\t---RESULTADOS---");
	System.out.println("Presupuesto total: $" + String.format("%,.2f", presupuestoTotal));
	System.out.println("Ginecología (40%): $" + String.format("%,.2f", Ginecologia));
	System.out.println("Traumatología (30%): $" + String.format("%,.2f", Traumatologia));
	System.out.println("Pediatría (30%): $" + String.format("%,.2f", Pedriatria));
	System.out.println("Suma total: $" + String.format("%,.2f", sumatotal));
	}
}