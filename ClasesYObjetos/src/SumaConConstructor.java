public class SumaConConstructor {
    int operando1;
    int operando2;

    // Si tenemos 2 o más constructores se le llama  sobrecarga de  constructores
    // Constructor  vacío
    public SumaConConstructor() {
    }

    //Constructor con parámetros
    public SumaConConstructor(int operando1, int operando2) {
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    void sumar() {
        var resultado = this.operando1 + this.operando2;
        System.out.println("El resultado de la suma es: " + resultado);
    }

    void Restar() {
        var resultado = this.operando1 - this.operando2;
        System.out.println("El resultado de la resta es: " + resultado);
    }

    public static void main(String[] args) {
        System.out.println("*** Aritmética utilizando números enteros ***");
        System.out.println();
        //Primer objeto
        var persona1 = new SumaConConstructor(5, 7);
        persona1.sumar();
        persona1.Restar();
        System.out.println();
        //Objeto2
        var persona2 = new SumaConConstructor();
        persona2.operando1 = 12;
        persona2.operando2 = 8;
        persona2.sumar();
        persona2.Restar();
    }
}
