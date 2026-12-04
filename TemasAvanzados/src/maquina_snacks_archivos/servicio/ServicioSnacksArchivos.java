package maquina_snacks_archivos.servicio;

import maquina_snacks_archivos.dominio.Snack;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ServicioSnacksArchivos implements IServicioSnacks {
    private final String NOMBRE_ARCHIVO = "snacks.txt";
    private List<Snack> snacks = new ArrayList<>();

    // constructor clase
    public ServicioSnacksArchivos() {
        // creamos el archivo si no existe
        var archivo = new File(NOMBRE_ARCHIVO);
        var existe = false;
        try {
            existe = archivo.exists();
            if (existe) {
                this.snacks = obtenerSnacks();
            } else {// creamos el archivo
                var salida = new PrintWriter(new FileWriter(archivo));
                salida.close(); // con esto se crea el archivo y se cierra
                System.out.println("Archivo creado: " + NOMBRE_ARCHIVO);
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error al crear el archivo: " + e.getMessage());
        }
        // Si no existe el archivo, cargamos algunos elementos iniciales
        if (!existe) {
            // Cargar algunos elementos iniciales
            cargarSnacksIniciales();
        }
    }

    private void cargarSnacksIniciales() {
        this.agregarSnack(new Snack("Papas", 70));
        this.agregarSnack(new Snack("Refresco", 50));
        this.agregarSnack(new Snack("Sandwich", 120));
    }

    private List<Snack> obtenerSnacks() {
        var snacks = new ArrayList<Snack>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(NOMBRE_ARCHIVO));
            for (String linea : lineas) {
                String[] lineaSnack = linea.split(",");
                var idSnack = lineaSnack[0];  //  no se usa el indice idSnack.
                var nombre = lineaSnack[1];
                var precio = Double.parseDouble(lineaSnack[2]);
                var snack = new Snack(nombre, precio);
                snacks.add(snack);// Agregamos el snack a la lista
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
        }
        return snacks;
    }

    @Override
    public void agregarSnack(Snack snack) {
        // Agregar en la lista en memoria.
        this.snacks.add(snack);
        //Guardar el nuevo snack en el archivo
        this.agregarSnackArchivo(snack);
    }

    private void agregarSnackArchivo(Snack snack) {
        boolean anexar = false;
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            anexar = archivo.exists();
            var salida = new PrintWriter(new FileWriter(archivo, anexar));
            salida.println(snack.escribirSnack()); // Escribimos la información del snack en el archivo
            salida.close(); // Se escribe la información en el archivo y se cierra
        } catch (Exception e) {
            System.out.println("Ërror al agregar el snack en el archivo: " + e.getMessage());
        }
    }

    @Override
    public void mostrarSnacks() {
        System.out.println(" --- Snacks disponibles en el inventario ---");
        var inventarioSnacks = "";
        for (var snack : this.snacks) {
            inventarioSnacks += snack.toString() + "\n";
        }
        System.out.println(inventarioSnacks);
    }

    @Override
    public List<Snack> getSnacks() {
        return this.snacks;
    }
}
