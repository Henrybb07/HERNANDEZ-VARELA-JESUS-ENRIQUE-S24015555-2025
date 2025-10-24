import java.util.Scanner;
class Problema6{
	public static void main (String[]args) {
	Scanner lector = new Scanner (System.in);
	System.out.print("Ingrese el número de hombres en el grupo.");
	int hombres = lector.nextInt();
	System.out.print("Ingrese el número de mujeres en el grupo.");
	int mujeres = lector.nextInt();

	int total= hombres + mujeres;
	double porcentajeH = (hombres * 100.0)/total;
	double porcentajeM = (mujeres * 100.0)/total;
	System.out.println("\t---RESULTADOS---");
	System.out.println("Total de estudiantes: " + total);
	System.out.println("Hombres: " + hombres + " equivalen a: " + porcentajeH + "%");
	System.out.println("Mujeres: " + mujeres + " equivalen a: " + porcentajeM +"%");
	}
}
