import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("! Bienvenido al parque de diversiones. \n Ingrese su nombre:");
        String nombre = scanner.nextLine();
        System.out.println("Hola, " + nombre + " Deseas crear una billetera para el parque de diversiones? (si/no)");
        String respuesta = scanner.nextLine().toLowerCase();
        if (respuesta.equals("si")) {
            BilleteraParque billetera = new BilleteraParque(100);
            System.out.println("Billetera creada exitosamente. Actualmente tienes " + billetera.getTickets() + " tickets.");

            int opcion;

            do {
                System.out.println("\n== Administrador de Billeteras para Parques Temáticos ==");
                System.out.println("1. Agregar tickets");
                System.out.println("2. Establecer tickets");
                System.out.println("3. Comprar premio");
                System.out.println("4. Establecer festivo");
                System.out.println("5. Salir");
                System.out.println("\nTu billetera tiene " + billetera.getTickets() + " boletos");
                System.out.print("\nIngrese la opción: ");
                opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        System.out.print("¿Cuántos boletos deseas agregar? ");
                        int agregar = scanner.nextInt();
                        billetera.agregarTickets(agregar);
                        break;

                    case 2:
                        System.out.print("Establecer saldo de tickets en: ");
                        int nuevoSaldo = scanner.nextInt();
                        billetera.setTickets(nuevoSaldo);
                        break;

                    case 3:
                        comprarPremio(billetera, scanner);
                        break;

                    case 4:
                        BilleteraParque.setFestivo();
                        if (BilleteraParque.getFestivo()) {
                            System.out.println("Ahora es un día festivo.");
                        } else {
                            System.out.println("Ya no es un día festivo.");
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opción no válida, intenta de nuevo.");
                }

            } while (opcion != 5);


        } else {
            System.out.println("Gracias por visitar el parque. ¡Hasta luego, " + nombre + "!");
        }
    }
    public static void comprarPremio (BilleteraParque billetera, Scanner scanner) {
                int[] precios = {150, 350, 600};
                String[] premios = {"Camiseta", "Sombrero", "Tenis"};

                boolean festivo = BilleteraParque.getFestivo();

                System.out.println("\nPremios disponibles:");
                if (festivo) {
                    System.out.println("¡Precios de vacaciones!");
                }

                for (int i = 0; i < premios.length; i++) {
                    int precio = festivo ? precios[i] / 2 : precios[i];
                    System.out.println((i + 1) + ". " + premios[i] + " (" + precio + " tickets)");
                }

                System.out.print("¿Qué premio desea comprar? ");
                int eleccion = scanner.nextInt();

                if (eleccion < 1 || eleccion > 3) {
                    System.out.println("Opción inválida.");
                    return;
                }

                int precioFinal = festivo ? precios[eleccion - 1] / 2 : precios[eleccion - 1];

                if (billetera.removerTickets(precioFinal)) {
                    System.out.println("Compraste un(a) " + premios[eleccion - 1] + " por " + precioFinal + " tickets.");
                } else {
                    System.out.println("No hay suficientes boletos para comprar un " + premios[eleccion - 1] + ".");
                }
    }
}