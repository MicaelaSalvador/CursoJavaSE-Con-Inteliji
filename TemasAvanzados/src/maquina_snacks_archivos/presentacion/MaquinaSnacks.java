package maquina_snacks_archivos.presentacion;

import maquina_snacks_archivos.dominio.Snack;
import maquina_snacks_archivos.servicio.IServicioSnacks;
import maquina_snacks_archivos.servicio.ServicioSnacksArchivos;
import maquina_snacks_archivos.servicio.ServicioSnacksLista;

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
        //Creamos el objeto para obtener el servicio de snacks (Lista)
        // IServicioSnacks servicioSnacks = new ServicioSnacksLista();
        IServicioSnacks servicioSnacks = new ServicioSnacksArchivos();
        //creamos la lista de productos  de tipo snack
        List<Snack> productos = new ArrayList<>();
        System.out.println("*** Máquina de Snacks ***");
        servicioSnacks.mostrarSnacks(); //Mostrar inventario de Snacks disponibles
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(opcion, consola, productos, servicioSnacks);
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
                4. Inventario Snacks
                5. Salir
                Elige una opción (1-4):\s""");
        //Leemos y retornamos la opción seleccionada.
        return Integer.parseInt(consola.nextLine());
    }

    //</editor-fold>
    //<editor-fold desc="Método ejecutarOpciones">
    private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos, IServicioSnacks servicioSnacks) {
        var salir = false;
        switch (opcion) {
            case 1 -> comprarSnack(consola, productos, servicioSnacks);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola, servicioSnacks);
            case 4 -> listaInventarioSnacks(consola, servicioSnacks);
            case 5 -> {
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
    private static void listaInventarioSnacks(Scanner consola, IServicioSnacks servicioSnacks) {
        servicioSnacks.mostrarSnacks();
    }

    //<editor-fold desc="Método comprarSnack">
    private static void comprarSnack(Scanner consola, List<Snack> productos, IServicioSnacks servicioSnacks) {
        System.out.print("Que snack deseas comprar(id)?");
        var idSnack = Integer.parseInt(consola.nextLine());
        var snackEncontrado = false;
        for (var snack : servicioSnacks.getSnacks()) {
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
    private static void agregarSnack(Scanner consola, IServicioSnacks servicioSnacks) {
        System.out.print("Nombre del snack:");
        var nombre = consola.nextLine();
        System.out.print("Precio del snack : ");
        var precio = Double.parseDouble(consola.nextLine());
        servicioSnacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("Snack agregado correctamente.");
        servicioSnacks.mostrarSnacks(); //Mostrar inventario de Snacks disponibles
    }
    //</editor-fold>
}
