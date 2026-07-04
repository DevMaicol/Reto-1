import java.util.Scanner;

public class Menu {
    public static void mostrarMenu() {
        System.out.println("\n MARTA PELUQUERÍA");
        System.out.println("1. Agendar reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Ver reporte del día");
        System.out.println("5. Salir.");
        System.out.print("Elige una opción:");
    }

    public static int leerOpcion(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("debes ingresar un número.");
            scanner.nextLine();
            System.out.print("Elige una opcion: ");
        }

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public static String leerTexto(Scanner scanner, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El nombre no puede quedar vacío");
        } while (true);
    }

    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            }

            System.out.println("Debes ingresar un número.");
            scanner.nextLine();
        }
    }
}
