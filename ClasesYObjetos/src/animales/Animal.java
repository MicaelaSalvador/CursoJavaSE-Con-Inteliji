package animales;

public class Animal {
    protected void comer() {
        System.out.println("Como muchas veces al día");
    }

    protected void dormir() {
        System.out.println("Duermo muchas horas");
    }
}

class   Perro extends Animal {
    public void hacersonido() {
        System.out.println("Puedo ladrar");
    }
    @Override
    protected void dormir(){
        System.out.println("Duermo 15 horas al día");
        System.out.println("Método de la clase Padre");
        super.dormir();
    }
}

class pruebaAnimal {
    public static void main(String[] args) {
        System.out.println("*** Ejemplo de Herencia ***");
        System.out.println("Clase padre, soy un animal");
        Animal animal1 = new Animal();
        animal1.comer();
        animal1.dormir();
        System.out.println();
        System.out.println(" clase hijo,soy un perro");
        Perro animal2 = new Perro();
        animal2.comer();
        animal2.dormir();
        animal2.hacersonido();
    }
}
