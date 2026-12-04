import java.util.HashMap;
import java.util.Map;

public class Mapa {
    public static void main(String[] args) {
        Map<String,String> persona = new HashMap<>();
        persona.put("nombre", "Carlos");
        persona.put("apellido", "Flores");
        persona.put("edad", "31");
       // nombres.put("edad", "31"); no se puede repetir la clave, si se repite se sobreescribe el valor
        System.out.println("Valores del mapa: ");
        persona.entrySet().forEach(System.out::println);
        System.out.println();
        System.out.println("Nuevos valores del mapa: ");
        persona.remove("apellido");
        persona.put("edad", "35");
        persona.entrySet().forEach(System.out::println);

        // Iterar el mapa por separado
        System.out.println();
        System.out.println("Iterando el mapa persona:");
        persona.forEach((clave, valor) -> {;
            System.out.println("Clave: " + clave + ", Valor: " + valor);
        });
    }
}
