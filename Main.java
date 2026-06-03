import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProcesadorPago procesador = new ProcesadorPago();

        System.out.println("=================================");
        System.out.println("     SISTEMA DE PAGOS");
        System.out.println("=================================");

        System.out.print("Ingrese el monto: S/ ");
        double monto = sc.nextDouble();

        System.out.println("\nSeleccione el método de pago:");
        System.out.println("1. Tarjeta");
        System.out.println("2. PayPal");
        System.out.println("3. Yape");
        System.out.print("Opción: ");

        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                procesador.setMetodo(new PagoTarjeta());
                break;

            case 2:
                procesador.setMetodo(new PagoPaypal());
                break;

            case 3:
                procesador.setMetodo(new PagoYape());
                break;

            default:
                System.out.println("Opción inválida.");
                sc.close();
                return;
             }
             procesador.realizarPago(monto);
              sc.close();
    }
}
