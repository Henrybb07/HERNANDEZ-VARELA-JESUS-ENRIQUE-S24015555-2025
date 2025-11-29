import java.util.Scanner;
class Problema_12{
    public static void main(String[] args){
        System.out.println("\t=== SISTEMA DE REGISTROS DE UNA TIENDA. ===");
        Scanner sc = new Scanner(System.in);
        // Declaración de variables
        double[] montosSemanal = new double[7];
        String[] diasSemana = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        double masmejor = 0;
        double montoTotal = 0;
        for(int i=0; i<7; i++){
            System.out.print("Ingrese el monto vendido el día " + diasSemana[i] + ": ");
            montosSemanal[i] = sc.nextDouble();
            if(montosSemanal[i] > masmejor){
                masmejor = montosSemanal[i];
            }
            montoTotal = montoTotal + montosSemanal[i];
        }
        System.out.println("-- El monto total vendido en la semana es: " + montoTotal);
        System.out.println("-- El monto más alto vendido en un día es: " + masmejor);
        sc.close();
    }
}