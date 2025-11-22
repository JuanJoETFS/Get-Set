public class Facturar {
    private double cantidad;
    private double precio;
    
    public Facturar(){
        this.cantidad = 0;
        this.precio = 0;
    }
    public Facturar(double cantidad,double precio){
        this.cantidad = cantidad;
        this.precio = precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
}
public double getPrecio() {
        return this.precio;
}
public double getCantidad() {
        return this.cantidad;
}
public double calcularventa(){
    double subtotal;
    double iva;
    double total;
    subtotal = this.cantidad * this.precio;
    iva = subtotal * 0.13;
    total=subtotal + iva;
    return total;
}
}