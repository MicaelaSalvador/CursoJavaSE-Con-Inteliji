package aritmetica;

public class Aritmetica {

    public int operador1;
    public int operador2;

    //  cuando existe dos o más constructores, se le llama sobrecarga de constructores
    public Aritmetica() {
    }

    public Aritmetica(int operador1, int operador2) {
        this.operador1 = operador1;
        this.operador2 = operador2;
        System.out.println("Operador this " + this);
    }

    public void Suma() {
        var resultado = this.operador1 + this.operador2;
        System.out.println("Resultado de la suma es  : " + resultado);
    }

    public void Resta() {
        var resultado = this.operador1 - this.operador2;
        System.out.println("Resultado de la resta : " + resultado);
    }

    public static class PruebaAritmetica {
        public static void main(String[] args) {
            System.out.println("*** Ejemplo de Aritmética ***");
            Aritmetica objeto1 = new Aritmetica(5, 7);
            System.out.println("Imprimir dirección objeto1" + objeto1);
            objeto1.Suma();
            objeto1.Resta();
            System.out.println();

            Aritmetica objeto2 = new Aritmetica();
            System.out.println("Imprimir dirección objeto2" + objeto2);
            objeto2.operador1 = 12;
            objeto2.operador2 = 8;
            objeto2.Suma();
            objeto2.Resta();
        }
    }
}
