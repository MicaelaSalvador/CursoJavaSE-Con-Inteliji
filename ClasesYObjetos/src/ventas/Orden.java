package ventas;

public class Orden {
    private final int idOrden;
    private Producto[] productos;
    private int contadorProductos;
    private static final int MAX_PRODUCTOS = 10;
    private static int contadorOrden;

    public Orden() {
        this.idOrden = ++Orden.contadorOrden;
        this.productos = new Producto[Orden.MAX_PRODUCTOS];
    }

    public void agregarProducto(Producto producto) {
        if (contadorProductos < Orden.MAX_PRODUCTOS)
            this.productos[this.contadorProductos++] = producto;
        else
            System.out.println("Se ha superado el número máximo de productos" + Orden.MAX_PRODUCTOS);
    }

    public double calcularTotal() {
        double total = 0;
        for (var i = 0; i < this.contadorProductos; i++) {
            var producto = productos[i];
            total += producto.getPrecio();
        }
        return total;
    }

//    public void mostrarOrden() {
//        System.out.println("id de la orden  :" + idOrden);
//        var totalOrden = this.calcularTotal();
//        System.out.println("\tEl total de la orden es  : " + totalOrden);
//        System.out.println("\tProductos de la orden : ");
//        for (var i = 0; i < this.contadorProductos; i++) {
//            System.out.println("\t\t" + productos[i]);
//        }
//    }

    @Override
    public String toString() {
        var resultado = "id de la orden  :" + this.idOrden + "\n";
        var totalOrden = this.calcularTotal();
        resultado += "\tEl total de la orden es  : " + totalOrden + "\n";
        resultado += "\tProductos de la orden : " + "\n";
        for (var i = 0; i < this.contadorProductos; i++) {
            resultado += "\t\t" + productos[i] + "\n";
        }
        return resultado;
    }
}
