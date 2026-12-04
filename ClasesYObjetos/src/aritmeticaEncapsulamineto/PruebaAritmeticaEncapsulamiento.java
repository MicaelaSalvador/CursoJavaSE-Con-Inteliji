package aritmeticaEncapsulamineto;

public class PruebaAritmeticaEncapsulamiento {
    public static void main(String[] args) {
        System.out.println(" *** Prueba de encapsulamiento *** ");
        System.out.println();
        // Objeto1
        Aritmetica objeto1 = new Aritmetica(5, 7);
        objeto1.Suma();
        objeto1.Restar();
        //objeto2
        System.out.println();
        Aritmetica objeto2 = new Aritmetica();
        objeto2.setOperando1(12);
        objeto2.setOperando2(6);
        objeto2.Suma();
        objeto2.Restar();
    }
}
