import java.util.Scanner;

public class Operaciones {
    private static final int MAX_RESERVAS = 10;
    private static String[] clientes = new String[MAX_RESERVAS];
    private static int[] horas = new int[MAX_RESERVAS];
    private static int[] servicios = new int[MAX_RESERVAS];
    private static int contador = 0;

    public static void agendar(Scanner scanner) {
        if (contador >= MAX_RESERVAS) {
            System.out.println("No hay cupo disponible para más reservas.");
            return;
        }

        String nombre = Menu.leerTexto(scanner, "Nombre del cliente: ");
        while (!Validador.nombreValido(nombre)) {
            nombre = Menu.leerTexto(scanner, "Nombre del cliente: ");
        }

        int hora;
        do {
            hora = Menu.leerEntero(scanner, "Hora (8 a 17): ");
            if (!Validador.horaValida(hora)) {
                System.out.println("La hora debe estar entre 8 y 17.");
            }
        } while (!Validador.horaValida(hora));

        while (Validador.horaOcupada(hora, horas, contador)) {
            System.out.println("Esa hora ya está ocupada.");
            hora = Menu.leerEntero(scanner, "Elige otra hora: ");
        }

        int servicio;
        do {
            servicio = Menu.leerEntero(scanner, "Servicio (1=Corte, 2=Tinte, 3=Manicure): ");
            if (!Validador.servicioValido(servicio)) {
                System.out.println("Servicio inválido. Elige 1, 2 o 3.");
            }
        } while (!Validador.servicioValido(servicio));

        clientes[contador] = nombre;
        horas[contador] = hora;
        servicios[contador] = servicio;
        contador++;

        System.out.println("Reserva agendada correctamente.");
    }

    public static void listar() {
        if (contador == 0) {
            System.out.println("Aún no hay reservas.");
            return;
        }

        System.out.println("\nReservas del día:");
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + clientes[i] + " | " + horas[i] + ":00 | " + nombreServicio(servicios[i]));
        }
    }

    public static void cancelar(Scanner scanner) {
        if (contador == 0) {
            System.out.println("No hay reservas para cancelar.");
            return;
        }

        int numeroReserva = Menu.leerEntero(scanner, "Número de reserva a cancelar: ");
        while (numeroReserva < 1 || numeroReserva > contador) {
            System.out.println("Ese número de reserva no existe.");
            numeroReserva = Menu.leerEntero(scanner, "Número de reserva a cancelar: ");
        }

        int indice = numeroReserva - 1;
        for (int i = indice; i < contador - 1; i++) {
            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }

        clientes[contador - 1] = null;
        horas[contador - 1] = 0;
        servicios[contador - 1] = 0;
        contador--;

        System.out.println("Reserva cancelada correctamente.");
    }

    public static void reporte() {
        int totalCitas = contador;
        int totalFacturado = 0;

        for (int i = 0; i < contador; i++) {
            totalFacturado += precioServicio(servicios[i]);
        }

        System.out.println("\nReporte del día");
        System.out.println("Total de citas: " + totalCitas);
        System.out.println("Dinero facturado: $" + totalFacturado);
    }

    private static String nombreServicio(int codigo) {
        switch (codigo) {
            case 1:
                return "Corte";
            case 2:
                return "Tinte";
            case 3:
                return "Manicure";
            default:
                return "Desconocido";
        }
    }

    private static int precioServicio(int codigo) {
        switch (codigo) {
            case 1:
                return 25000;
            case 2:
                return 60000;
            case 3:
                return 30000;
            default:
                return 0;
        }
    }
}
