
package Modelo;

public class Arma extends Estadistica{

    private String nombre;
    private String tipo;

    public Arma() {
    }

    public Arma(String nombre, String tipo, String destruccion, String control, int danno, int cadencia, int municion, int capacidadMax, double velocidadRecarga, double tiempoApuntado) {
        super(destruccion, control, danno, cadencia, municion, capacidadMax, velocidadRecarga, tiempoApuntado);
        this.nombre = nombre;
        this.tipo = tipo;
        
    }
 
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "-Nombre: " + nombre + "\n "
                + "Tipo: " + tipo;
    }
}

