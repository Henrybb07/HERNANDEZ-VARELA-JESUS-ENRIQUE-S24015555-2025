import java.util.Scanner;
class Problema_6{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("\t===Calificaciones de estudiantes===");
        for(int i=1; i<=5; i++){
            System.out.print("Ingrese la calificacion del estudiante "+i+": ");
            double calificacion = sc.nextDouble();
            if(calificacion >= 6){
                System.out.println("El estudiante "+i+" aprobo con una calificacion de: "+calificacion);
            } else {
                System.out.println("El estudiante "+i+" reprobo con una calificacion de: "+calificacion);
            }
        }
    }
}