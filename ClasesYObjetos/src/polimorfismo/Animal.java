package polimorfismo;

public class Animal {
    protected void hacerSonido() {
        System.out.println("El animal hace un sonido.");
    }
}

class Perro extends Animal {
    @Override
    protected void hacerSonido() {
        System.out.println("El perro hace wauf");
    }
}

class Gato extends Animal {
    @Override
    protected void hacerSonido() {
        System.out.println("El gato hace miau");
    }
}

class PruebaAnimal {
    // Método Polimórfico
    static void ImprimirSonido(Animal animal) {
        animal.hacerSonido();
    }

    public static void main(String[] args) {
        // Objeto de la clase Padre(animal)
        Animal animal1 = new Animal();
        ImprimirSonido(animal1);

        //Objeto de tipo perro
        System.out.println();
        Perro perro1 = new Perro();
        ImprimirSonido(perro1);

        // Objeto de tipo gato
        System.out.println();
        Gato gato1 = new Gato();
        ImprimirSonido(gato1);
    }
}