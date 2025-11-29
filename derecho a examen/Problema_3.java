import java.util.Scanner;
public class Problema_3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\t===Cajero automático=== ");
        System.out.println("¿Desea realizar una operación? (Sí/No)");
        String decision = scanner.nextLine();
        double monto = 1000.00;
        String respuesta;  
        do {
            //Menú.
            System.out.println("\t=== Menú ===");
            System.out.println("Elija una opción:");   
            System.out.println("1. Consulta.");
            System.out.println("2. Pago del mes.");
            System.out.println("3. Pago de adeudo.");
            System.out.println("4. Salir.");
            int opción = scanner.nextInt();
            scanner.nextLine(); //Limpiador de buffer
            //Cajero.
            switch (opción) {
                case 1:
                    System.out.println("--- Consulta ---");
                    System.out.println("Adeudo actual: $" + monto);
                    System.out.println("¿Desea realizar otra operación? (Sí/No)");
                    decision = scanner.nextLine();
                    break;
                case 2:
                    System.out.println("--- Pago del mes ---");
                    System.out.println("Adeudo del mes: $" + monto);
                    System.out.println("¿Desea realizar el pago? (Sí/No)");
                    respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("Sí") || respuesta.equalsIgnoreCase("Si")) {
                        monto = 0.00;
                        System.out.println("Pago realizado con éxito.");
                        System.out.println("Nuevo adeudo: $" + monto);
                    } else {
                        System.out.println("Pago cancelado.");
                    }
                    System.out.println("¿Desea realizar otra operación? (Sí/No)");
                    decision = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("--- Pago de adeudo ---");
                    System.out.println("Adeudo total: $" + monto);
                    System.out.println("¿Desea realizar el pago? (Sí/No)");
                    respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("Sí") || respuesta.equalsIgnoreCase("Si")) {
                        monto = 0.00;
                        System.out.println("Pago realizado con éxito.");
                        System.out.println("Nuevo adeudo: $" + monto);
                    } else {
                        System.out.println("Pago cancelado.");
                    }
                    System.out.println("¿Desea realizar otra operación? (Sí/No)");
                    decision = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero automático.");
                    decision = "No";
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, elija una opción del menú.");
            }
        } while (decision.equalsIgnoreCase("Sí") || decision.equalsIgnoreCase("Si"));
        scanner.close();
    }
}