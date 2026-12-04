package excepciones;

public class Aritmetica {
    public static int Division(int numerador, int denominador) throws Exception {
        if (denominador == 0)
            throw new Exception("División entre cero");
        return numerador / denominador;
    }
}
