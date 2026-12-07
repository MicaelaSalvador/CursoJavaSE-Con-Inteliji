package zona_fit.presentacion;

import zona_fit.datos.ClienteDAO;
import zona_fit.datos.IClienteDAO;
import zona_fit.dominio.Cliente;

import java.util.Scanner;

public class ZonaFitApp {
    public static void main(String[] args) {
        zonaFitApp();
    }

    private static void zonaFitApp() {
        var salir = false;
        var consola = new Scanner(System.in);
        //  Creamos un objeto de la clase ClienteDAO
        IClienteDAO clienteDao = new ClienteDAO();
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(consola, opcion, clienteDao);
            } catch (Exception e) {
                System.out.println("Error al ejecutar opciones" + e.getMessage());
            }
            System.out.println();
        }
    }

    private static int mostrarMenu(Scanner consola) {
        System.out.print("""
                *** Zona Fit (GYM) ***
                1. Listar clientes
                2. Buscar cliente
                3. Agregar cliente
                4. Agregar cliente
                5. Eliminar cliente
                5. Salir
                Elija una opción : \s""");
        var opcion = Integer.parseInt(consola.nextLine());
        return opcion;
    }

    private static boolean ejecutarOpciones(Scanner consola, int opcion, IClienteDAO clienteDAO) {
        var salir = false;
        switch (opcion) {
            case 1 -> { // 1.- Listar clientes
                var clientes = clienteDAO.listarCliente();
                clientes.forEach(System.out::println);
            }
            case 2 -> {// 2. Buscar cliente
                System.out.print("Ingrese el ID del cliente : ");
                var idCliente = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(idCliente);
                var encontrado = clienteDAO.buscarClientePorId(cliente);
                if (encontrado)
                    System.out.println("Cliente encontrado " + cliente);
                else
                    System.out.println("Cliente no encontrado " + cliente);
            }
            case 3 -> {  //3. agregar un cliente
                System.out.println("---  Agregar cliente ----");
                System.out.print(" Nombre  : ");
                var nombre = consola.nextLine();
                System.out.print("Apellido : ");
                var apellido = consola.nextLine();
                System.out.print("Membresia : ");
                var membresia = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(nombre, apellido, membresia);
                var agregado = clienteDAO.agregarCliente(cliente);
                if (agregado)
                    System.out.println("Cliente agregado " + cliente);
                else
                    System.out.println("No se agrego el cliente " + cliente);
            }
            case 4 -> { // 4. Actualizar cliente
                System.out.println("-- Actualizar cliente ---");
                System.out.print("Id  Cliente : ");
                var idCliente = Integer.parseInt(consola.nextLine());
                System.out.print("Nombre : ");
                var nombre = consola.nextLine();
                System.out.print("Apellido  : ");
                var apellido = consola.nextLine();
                System.out.print("Membresía : ");
                var membresia = Integer.parseInt(consola.nextLine());

                var cliente = new Cliente(idCliente, nombre, apellido, membresia);
                var actualizado = clienteDAO.modificarCliente(cliente);
                if (actualizado)
                    System.out.println("Cliente actualzado  : " + cliente);
                else
                    System.out.println("No se actualizó el cliente " + cliente);
            }
            case 5 -> { // Eliminar cliente
                System.out.println("--- Eliminar cliente ---");
                System.out.print("Ingrese el ID :");
                var idCliente = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(idCliente);
                var eliminado = clienteDAO.eliminarCliente(cliente);
                if (eliminado)
                    System.out.println("Cliente eliminado :" + cliente);
                else
                    System.out.println("El cliente no se eliminó " + cliente);
            }
            case 6 -> {
                System.out.println("Hata pronto !!!");
                salir =true;
            }
            default -> System.out.println("Opción no reconocida " + opcion);
        }
        return salir;
    }

}

