package gm.zona_fit;

import com.sun.jdi.IncompatibleThreadStateException;
import gm.zona_fit.excepcion.MembresiaDuplicadaException;
import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

//@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner {
    @Autowired
    private IClienteServicio clienteServicio;
    private static final Logger logger = LoggerFactory.getLogger(ZonaFitApplication.class);
    String nl = System.lineSeparator();

    public static void main(String[] args) {
        logger.info("Iniciando la aplicación");
        // Levantar la fabrica de spring
        SpringApplication.run(ZonaFitApplication.class, args);
        logger.info("Aplicación finalizada");
    }

    @Override
    public void run(String... args) throws Exception {
        zonaFitApp();
    }

    private void zonaFitApp() {
        logger.info(nl + "*** Aplicación zona fit (GYm) ***" + nl);
        var salir = false;

        var consola = new Scanner(System.in);
        while (!salir) {
            var opcion = mostrarMenu(consola);
            salir = ejecutarOpciones(consola, opcion);
            logger.info(nl);
        }
    }

    private int mostrarMenu(Scanner consola) {
        logger.info("""
                1. Listar clientes
                2. Buscar cliente
                3. Agregar cliente
                4. Modificar cliente
                5. Eliminar cliente
                6. Salir
                Elige una opción : \t""");
        var opcion = Integer.parseInt(consola.nextLine());
        return opcion;
    }

    private boolean ejecutarOpciones(Scanner consola, int opcion) {
        var salir = false;
        switch (opcion) {
            case 1 -> { // 1. Listar clientes
                logger.info(nl + "--- Listado de clientes  ---" + nl);
                List<Cliente> clientes = clienteServicio.ListarCliente();
                clientes.forEach(cliente -> logger.info(cliente.toString() + nl));
            }
            case 2 -> {//2 .Buscar clientes por id
                logger.info(nl + "Buscar cliente por id " + nl);
                logger.info("Id cliente a buscar :");
                var idCliente = Integer.parseInt(consola.nextLine());
                Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
                if (cliente != null)
                    logger.info(nl + "Cliente encontrado  " + cliente + nl);
                else
                    logger.info(nl + "Cliente no encontrado  " + cliente + nl);
            }
            case 3 -> { // 3. Agregar clientes
                logger.info(" ---  Agregar cliente  ---" + nl);
                logger.info("Nombre : ");
                var nombre = consola.nextLine();
                logger.info("Apellido : ");
                var apellido = consola.nextLine();
                logger.info("Membresía : ");
                var membresia = Integer.parseInt(consola.nextLine());

                // Validación amigable previa
                if (clienteServicio.existeMembresia(membresia)) {
                    var dueno = clienteServicio.buscarClientePorMembresia(membresia).orElse(null);
                    String extra = (dueno != null)
                            ? "y pertenece a " + dueno.getNombre() + " " + dueno.getApellido() : "";
                    logger.info("La membresía " + membresia + "ya existe " + extra + nl);
                } else {
//                    Cliente cliente = new Cliente();
//                    cliente.setNombre(nombre);
//                    cliente.setApellido(apellido);
//                    cliente.setMembresia(membresia);
//                    clienteServicio.guardarCliente(cliente);
                    Cliente nuevo = new Cliente(null, nombre, apellido, membresia);
                    try {
                        clienteServicio.guardarCliente(nuevo);
                        logger.info("Cliente agregado " + nuevo + nl);
                    } catch (MembresiaDuplicadaException e) {
                        logger.info(" " + e.getMessage() + nl);
                    }
                }

            }
            case 4 -> {// Actualizar cliente
                logger.info("---  Actualizar  cliente --- " + nl);
                logger.info(" Id Cliente : ");
                var idCliente = Integer.parseInt(consola.nextLine());
                var cliente = clienteServicio.buscarClientePorId(idCliente);
                if (cliente == null) {
                    logger.info(" No existe un cliente con este Id " + idCliente + nl);
                } else {
                    logger.info("Nombre : ");
                    var nombre = consola.nextLine();
                    logger.info("Apellido : ");
                    var apellido = consola.nextLine();
                    logger.info("Membresia : ");
                    var membresia = Integer.parseInt(consola.nextLine());

                    // Validación amigable : Esa membresía ya la tiene otro cliente
                    if (clienteServicio.existeMembresiaEnOtroCliente(membresia, idCliente)) {
                        var dueno = clienteServicio.buscarClientePorMembresia(membresia).orElse(null);
                        String extra = (dueno != null)
                                ? "y pertenece a " + dueno.getNombre() + " " + dueno.getApellido() : "";
                        logger.info("La membresía " + membresia + " ya existe " + extra + nl);
                    } else {
                        cliente.setNombre(nombre);
                        cliente.setApellido(apellido);
                        cliente.setMembresia(membresia);
                        try {
                            clienteServicio.guardarCliente(cliente);
                            logger.info("Cliente Actualizado " + cliente + nl);
                        } catch (MembresiaDuplicadaException e) {
                            logger.info(" " + e.getMessage() + nl);
                        }
                    }
                }

            }
            case 5 -> { //  Eliminar cliente
                logger.info("--- Eliminar cliente ---" + nl);
                logger.info("Id del Cliente : ");
                var idCliente = Integer.parseInt(consola.nextLine());
                var cliente = clienteServicio.buscarClientePorId(idCliente);
                if (cliente != null) {
                    clienteServicio.eliminarCliente(cliente);
                    logger.info("Cliente eliminado con Id " + cliente);
                } else
                    logger.info("El cliente con id " + idCliente + "no se pudo eliminar");
                logger.info(nl);
            }
            case 6 ->{// 6. Salir
                logger.info("Hasta pronto !!!" + nl + nl);
                salir= true;
            }
            default -> logger.info("Opción no reconocida" + opcion + nl);
        }
        return salir;
    }
}
