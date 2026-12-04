package archivos;

import java.io.BufferedReader;
import java.io.File;

public class LeerArchivo {
    public static void main(String[] args) {
        // Leer el archivo
        var nombreArchivo = "mi_archivo.txt";
        var archivo = new File(nombreArchivo);
        try {
            System.out.println("Contenido del archivo: " + nombreArchivo);
            //Abrir el archivo para lectura
            var entrada = new BufferedReader(new java.io.FileReader(archivo));
            // Leemos  linea a linea del archivo
            var linea = entrada.readLine();
            //Leemos todas las lineas del archivo hasta que no haya mas lineas
            while (linea != null) {
                System.out.println(linea);
                // Antes de terminar el ciclo nos movemos a la siguiente linea
                linea = entrada.readLine();
            }
            // cerramos el archivo
            entrada.close();
        } catch (Exception e) {
            System.out.println("Ocurrió un error al leer el archivo" + e.getMessage());
        }
    }
}
