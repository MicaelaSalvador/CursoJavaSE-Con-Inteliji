public class Persona {
    String nombre;
    String apellido;

    void mostrarPersona() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
    }

    public static void main(String[] args) {
        System.out.println("*** Creación de Clases y Objetos Persona ***");

        //Objeto 1
        Persona persona1 = new Persona();
        persona1.nombre = "Layla";
        persona1.apellido = "Acosta";
        persona1.mostrarPersona();

        System.out.println();
        //Segundo Objeto

        Persona  persona2 = new Persona();
        persona2.nombre = "Ian";
        persona2.apellido = "Gomez";
        persona2.mostrarPersona();
    }
}
