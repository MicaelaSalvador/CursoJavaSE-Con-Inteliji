package maquina_snacks;

import java.util.ArrayList;
import java.util.List;

public class Snacks {
    private static final List<Snack> snacks;

    //Bloque estático inicializador.
    static {
        snacks = new ArrayList<>();
        snacks.add(new Snack("Papas", 70));
        snacks.add(new Snack("Refresco", 50));
        snacks.add(new Snack("Sandwich", 20));
    }

    //<editor-fold desc="Método agregarSnack">
    public static void agregarSnack(Snack snack) {
        snacks.add(snack);
    }
    //</editor-fold>

    //<editor-fold desc="Método mostrarSnacks">
    public static void mostrarSnacks() {
        var inventarioSnacks = "";
        for (var snack : snacks) {
            inventarioSnacks += snack.toString() + "\n";
        }
        System.out.println("------ Snacks en el  Inventario -----");
        System.out.println(inventarioSnacks);
    }
    //</editor-fold>
    //<editor-fold desc="Método getSnacks">
    public static List<Snack> getSnacks() {
        return snacks;
    }
   //</editor-fold>
}
