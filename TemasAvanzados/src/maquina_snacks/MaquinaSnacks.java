package maquina_snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {

    public static void main(String[] args) {
        maquinaSnacks();
    }

    //<editor-fold desc="Método maquinaSnacks">
    public static void maquinaSnacks() {
        var salir = false;
        var consola = new Scanner(System.in);
        //creamos la lista de productos  de tipo snack
        List<Snack> productos = new ArrayList<>();
        System.out.println("*** Máquina de Snacks ***");
        Snacks.mostrarSnacks(); //Mostrar inventario de Snacks disponibles
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(opcion, consola, productos);
            } catch (Exception e) {
                System.out.println("Ocurrió un error : " + e.getMessage());
            } finally {
                System.out.println(); // imprime un salto de linea con cada iteración
            }
        }
    }
    //</editor-fold>
    //<editor-fold desc="Método mostrarMenu">
    private static int mostrarMenu(Scanner consola) {
        System.out.print("""
                Menú de opciones:
                1. Comprar Snack
                2. Mostrar ticket
                3. Agregar nuevo Snack
                4. Salir
                Elige una opción (1-4):\s""");
        //Leemos y retornamos la opción seleccionada.
        return Integer.parseInt(consola.nextLine());
    }

    //</editor-fold>
    //<editor-fold desc="Método ejecutarOpciones">
    private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos) {
        var salir = false;
        switch (opcion) {
            case 1 -> comprarSnack(consola, productos);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola);
            case 4 -> {
                System.out.println("Saliendo de la máquina de snacks...");
                System.out.println("Gracias por su compra, vuelva pronto.");
                salir = true;
            }
            default -> {
                System.out.println("Opción inválida. Por favor, elige una opción válida (1-4).");
                System.out.println("La opción ingresada fue: " + opcion);
            }
        }
        return salir;
    }
//</editor-fold>
    //<editor-fold desc="Método comprarSnack">
    private static void comprarSnack(Scanner consola, List<Snack> productos) {
        System.out.print("Que snack deseas comprar(id)?");
        var idSnack = Integer.parseInt(consola.nextLine());
        var snackEncontrado = false;
        for (var snack : Snacks.getSnacks()) {
            if (idSnack == snack.getIdSnack()) {
                //Agregamos el snack a la lista de productos comprados
                productos.add(snack);
                System.out.println("ok,Snack agregado :" + snack);
                snackEncontrado = true;
                break;
            }
        }
        if (!snackEncontrado) {
            System.out.println("Id de snack no encontrado: " + idSnack);
        }
    }

    //</editor-fold>
    //<editor-fold desc="Método mostrarTicket">
    private static void mostrarTicket(List<Snack> productos) {
        var ticket = "*** Ticket de Venta ***\n";
        var total = 0.0;
        for (var producto : productos) {
            ticket += "\n\t" + producto.getNombre() + " - $" + producto.getPrecio();
            total += producto.getPrecio();
        }
        ticket += "\n\tTotal -> $" + total;
        System.out.println(ticket);
    }

    //</editor-fold>>
    //<editor-fold desc="Método agregarSnack">
    private static void agregarSnack(Scanner consola) {
        System.out.print("Nombre del snack:");
        var nombre = consola.nextLine();
        System.out.print("Precio del snack : ");
        var precio = Double.parseDouble(consola.nextLine());
        Snacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("Snack agregado correctamente.");
        Snacks.mostrarSnacks(); //Mostrar inventario de Snacks disponibles
    }
    //</editor-fold>
}
