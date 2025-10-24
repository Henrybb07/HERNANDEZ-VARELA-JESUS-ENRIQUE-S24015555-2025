import java.util.Scanner;
class Problema10{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\t===Ingrese las calificaciones de las 3 materias más dificiles===");
	System.out.println("Calificación materia 1: ");
	double Materia1 = sc.nextDouble();
	System.out.println("Calificación materia 2: ");
	double Materia2 = sc.nextDouble();
	System.out.println("Calificación materia 3: ");
	double Materia3 = sc.nextDouble();
	
	double PromedioGeneral = (Materia1 + Materia2 + Materia3)/3;

	System.out.println("\t---RESULTADOS---");
	System.out.println("Materia 1: " + Materia1);
	System.out.println("Materia 2: " + Materia2);
	System.out.println("Materia 3: " + Materia3);
	System.out.println("Promedio General" + String.format("%.2f", PromedioGeneral));
	}
}
