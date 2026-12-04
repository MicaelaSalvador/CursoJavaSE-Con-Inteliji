package persona;

public class pruebaPersona {
    public static void main(String[] args) {
        System.out.println("*** Creación de Clases y Objetos Persona ***");

        //Objeto 1
        System.out.println("Imprimir el  contado : " + Persona.getContadorPersonas());
        Persona persona1 = new Persona("Layla", "Acosta");
        //persona1.mostrarPersona();
        System.out.println(persona1.toString());
        System.out.println("Imprimir el contador : " + Persona.getContadorPersonas());

        System.out.println();
        //Segundo Objeto

        Persona persona2 = new Persona("Ian", "Gómez");
        System.out.println(persona2.toString());
        // persona2.setNombre("Ian");
        //persona2.setApellido("Gómez");
//        System.out.println(persona2.toString());
        System.out.println("Imprimir el  contador : " + Persona.getContadorPersonas());
    }
}
