import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Listas {
    public static void main(String[] args) {
        List<String> miLista = new ArrayList<>();
        miLista.add("Lunes");
        miLista.add("Martes");
        miLista.add("Miercoles");
        miLista.add("Jueves");
        miLista.add("Viernes");
        miLista.add("Sábado");
        miLista.add("Domingo");
//        for (String elemento : miLista) {
//            System.out.println("Día de la semana : " + elemento);
//        }

        System.out.println();
        // Función lambda
//        miLista.forEach(elemento -> {
//            System.out.println("Día de la semana : " + elemento);
//        });

        miLista.forEach(System.out::println);
        System.out.println();
        List<String> nombres = Arrays.asList("Juan", "Pedro", "María", "Ana");
        System.out.println("Lista de nombres:");
        nombres.forEach(System.out ::println);

    }
}
