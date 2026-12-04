package archivos;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class LeerTodo {
    public static void main(String[] args) {
        var nombreArchivo = "mi_archivo.txt";
        try {
            // Leer todo el contenido del archivo
            List<String> lineas = Files.readAllLines(Paths.get(nombreArchivo));
            // Imprimir todas las líneas
//            for (String linea : lineas) {
//                System.out.println(linea);
//            }
            // Imprimir todas las líneas usando forEach
            lineas.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Ocurrió un error al leer el archivo" + e.getMessage());
        }
    }
}
