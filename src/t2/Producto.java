package t2;

public class Producto {
    private String nombre;
    private double precio;

    public Producto() {
        this.nombre = "nombre no definido";
        this.precio = 0.0;
    }     

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    
    }
    public void mostrarProducto(){  {
        System.out.println("Producto: " + nombre + ", Precio: $" + precio );
    }

    }
}
          