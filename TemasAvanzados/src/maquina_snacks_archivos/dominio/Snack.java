package maquina_snacks_archivos.dominio;

import java.io.Serializable;
import java.util.Objects;

public class Snack implements Serializable {
    private static int contadorSnacks = 0;
    private int idSnack;
    private String nombre;
    private double precio;

    // constructor vacío  o sin parámetros.
    public Snack() {
        this.idSnack = ++Snack.contadorSnacks;
    }

    // Constructor donde se define parámetros
    public Snack(String nombre, double precio) {
        this();
        this.nombre = nombre;
        this.precio = precio;
    }

    // <editor-fold desc="Getters y Setters">
    public static int getContadorSnacks() {
        return contadorSnacks;
    }

    public int getIdSnack() {
        return this.idSnack;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    //</editor-fold>

    //<editor-fold desc="Métodos toString">
    @Override
    public String toString() {
        return "Snack{" +
                "idSnack=" + idSnack +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
//</editor-fold>

    public  String escribirSnack(){
        return  idSnack + "," + nombre + "," + precio;
    }

    //<editor-fold desc="Métodos equals">
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Snack snack = (Snack) o;
        return idSnack == snack.idSnack && Double.compare(precio, snack.precio) == 0 && Objects.equals(nombre, snack.nombre);
    }

    //</editor-fold>

    //<editor-fold desc="Métodos hashCode">
    @Override
    public int hashCode() {
        return Objects.hash(idSnack, nombre, precio);
    }
    //</editor-fold>
}
