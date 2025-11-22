public class Descuento {
    private double cantidad;
    private double precio;
    private double descuento;
    private double porcentajeDescuento;
    private double calcularDescuento(){
        double subtotal;
        double descuento;
        subtotal = this.cantidad * this.precio;
        if(subtotal > 100 && subtotal <= 500){
            porcentajeDescuento = 0.05;
        } else if (subtotal > 500 && subtotal <=1000){
            porcentajeDescuento = 0.10;
        } else if (subtotal > 1000){
            porcentajeDescuento = 0.15;
        } else {
            porcentajeDescuento = 0;
        }
        descuento = subtotal * porcentajeDescuento;
        return descuento;
    }

    public Descuento(){
        this.precio = 0;
        this.cantidad = 0;
        }
    public Descuento(double cantidad, double precio){
        this.cantidad = cantidad;
        this.precio = precio;
        this.descuento = calcularDescuento();
    }

    public double getDescuento() {
        return this.descuento;
    }
    
}
