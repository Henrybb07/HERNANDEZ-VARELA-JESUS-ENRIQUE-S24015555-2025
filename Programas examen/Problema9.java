import java.util.Scanner;
class Problema9{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("Ingrese el salario del trabajador: $ ");
	double SalarioAnterior = sc.nextDouble();
	
	double aumento = SalarioAnterior * 0.25;
	double NuevoSalario = SalarioAnterior + aumento;

	System.out.println("\t---Calculo nuevo salario---");
	System.out.println("Salario anterior " + String.format("%.2f", SalarioAnterior));
	System.out.println("Incremento (25%)" + String.format("%.2f", aumento));
	System.out.println("Nuevo Salario: $" + String.format("%.2f", NuevoSalario));
	}
}
