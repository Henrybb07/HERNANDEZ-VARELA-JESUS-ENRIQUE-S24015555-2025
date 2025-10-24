import java.util.Scanner;
class Problema12{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("Ingrese la categoría del empleado (1,2,3 o 4): ");
	int Categoria = sc.nextInt();
	double SalarioHora = 0;
	switch (Categoria) {
	case 1:
		SalarioHora = 20000;
	break;
	case 2:
		SalarioHora = 15000;
	break;
	case 3:
		SalarioHora = 10000;
	break;
	case 4:
		SalarioHora = 7500;
	break;
	default: 
		System.out.println("Categoría Inválidad");
		return;
	} 
	System.out.println("Ingrese el número de horas trabajadas: ");
	int Horas = sc.nextInt();	

	double SalarioBase = SalarioHora * Horas;
	double DescuentoSalud = SalarioBase * 0.072;
	double SalarioDescuento = SalarioBase - DescuentoSalud;

	double subsidio = 0;
	if (SalarioBase < 1000000) {
	subsidio = SalarioBase * 0.15;
	}
	double SalarioFinal = SalarioDescuento + subsidio;
	System.out.println("\t ---DETALLE DE PAGO---");
	System.out.println("Categoría: " + Categoria);
	System.out.println("Horas trabajas: " + Horas);
	System.out.println("Salario por horas: $" + String.format("%,.0f", SalarioHora));
	System.out.println("Salario Base: $" + SalarioBase);
	System.out.println("Descuento salud (7.2%): $" + String.format("%,.0f", DescuentoSalud));
	if (subsidio > 0){
		System.out.println("Subsidio (15%): $ "+ String.format("%,.0f", subsidio));
	}
	else {
		System.out.println("Subsidio: $0 (No aplica)");
	}
	System.out.println("Salario Final: $ " + String.format("%,.0f", SalarioFinal));
	}
}