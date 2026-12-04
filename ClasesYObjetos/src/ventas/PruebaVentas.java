package ventas;

public class PruebaVentas {
    public static void main(String[] args) {
        System.out.println(" *** Sistema de Ventas *** ");
        Producto prodc1 = new Producto("Blusa", 30.00);
//        System.out.println(prodc1);
        Producto prodc2 = new Producto("Zapatos", 50.00);
//        System.out.println(prodc2);
        //Primera orden
        Orden orden1 = new Orden();
        orden1.agregarProducto(prodc1);
        orden1.agregarProducto(prodc2);
        System.out.println(orden1);
    }
}
