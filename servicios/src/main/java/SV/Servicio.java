package SV; 
public class Servicio { 
    private String nombre; 
    private String codigo; 
    private double precio; 
    private String proveedor; 
    public String toString() { return nombre + " (" + codigo + ") - $" + precio + " - " + proveedor; } 
} 
