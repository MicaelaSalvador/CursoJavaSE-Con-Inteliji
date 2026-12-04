public class Excepciones {
    public static void main(String[] args) {
        int valo1 = 10, valor2 = 0;
        try {
            var resultado = valo1 / valor2;
            System.out.println("Resltado de la división : " + resultado);
        } catch (Exception e) {
            System.out.println("Ocurrió un error : " + e);
        }
    }
}
