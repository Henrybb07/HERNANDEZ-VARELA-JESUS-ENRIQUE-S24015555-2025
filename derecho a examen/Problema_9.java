import java.util.Scanner;
class Problema_9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("\t=== SISTEMA DE CALIFICACIONES ==="); //titulo del programa
        //declaracion de variables antes del ciclo
        double suma = 0; 
        double promedio = 0;
        double[] calificaciones = new double[6];
        for (int  i=0; i < calificaciones.length; i++) {
            System.out.print("Ingrese la calificacion del estudiante " + (i + 1) + ": ");
            calificaciones[i] = sc.nextDouble();
            suma = suma + calificaciones[i];
            promedio = suma / calificaciones.length;
        }
        System.out.println("El promedio de las calificaciones es: " + promedio);
        sc.close();
    }
}