public interface Traductor {
    //public  y abstract
    void traducir();

    // Método con implementación por default
    default void iniciarTraductor() {
        System.out.println("Iniciando traductor ...");
    }
}
class Ingles  implements Traductor{
    public void  iniciarTraductor(){
        System.out.println("Iniciando traductor en Inglés");
    }
    @Override
    public  void traducir(){
        System.out.println("Traduciendo al Inglés ......");
    }
}
class Frances implements Traductor{
    @Override
    public  void iniciarTraductor(){
        System.out.println("Iniciando traductor en Frances");
    }
    public void traducir(){
        System.out.println("Traduciendo al Francés");
    }
}

class PruebaTraductor{
    public static void main(String[] args) {
        Traductor ingles = new Ingles();
        ingles.iniciarTraductor();
        ingles.traducir();
        System.out.println();
        Traductor frances = new Frances();
        frances.iniciarTraductor();
        frances.traducir();
    }
}