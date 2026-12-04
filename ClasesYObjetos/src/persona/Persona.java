package persona;

public class Persona {
    private static int contadorPersonas = 0;
    private String nombre;
    private String apellido;
    private int IdPersona;

    // public Persona( ) {
    //}

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
        // Incrementa el atributo static
        //Persona.contadorPersonas++;
        this.IdPersona = ++Persona.contadorPersonas;
    }

    @Override
    public String toString() {
        return "Id Persona : " + IdPersona + " nombre : " + this.nombre + ",  Apellido : " + this.apellido;
    }

//public void mostrarPersona() {
//    System.out.println("Nombre : " + this.nombre);
    //  System.out.println("Apellido : " +this.apellido);
//}

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public  static int getContadorPersonas() {
        return Persona.contadorPersonas;
    }
}
