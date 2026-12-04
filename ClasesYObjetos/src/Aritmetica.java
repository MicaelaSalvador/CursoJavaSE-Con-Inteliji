public class Aritmetica {
    int operando1;
    int operando2;

    void Sumar() {
        var resultado = operando1 + operando2;
        System.out.println(" El resultado de la suma es  :" + resultado);
    }

    void Resta() {
        var resultado = operando1 - operando2;
        System.out.println("El resultado de la resta es  : " + resultado);
    }

    public static void main(String[] args) {
        System.out.println("*** Operaciones Aritmeticas ***");
        System.out.println();
        // Operación uno
        Aritmetica aritmetica1 = new Aritmetica();
        aritmetica1.operando1 = 5;
        aritmetica1.operando2 = 7;
        aritmetica1.Sumar();
        aritmetica1.Resta();

        //Operación dos
        System.out.println();
        Aritmetica aritmetica2 = new Aritmetica();
        aritmetica2.operando1 = 12;
        aritmetica2.operando2 = 16;
        aritmetica2.Sumar();
        aritmetica2.Resta();
    }
}
