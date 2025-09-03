
package Modelo;

public class Habilidad {

    private String nombreHabilidad;
    private int cantidadUsos;
    private String descripcion;

    public Habilidad() {
    }

    public Habilidad(String nombreHabilidad, int cantidadUsable, String descripcion) {
        this.nombreHabilidad = nombreHabilidad;
        this.cantidadUsos = cantidadUsable;
        this.descripcion = descripcion;
    }

    
    
    public String getNombreHabilidad() {
        return nombreHabilidad;
    }

    public void setNombreHabilidad(String nombreHabilidad) {
        this.nombreHabilidad = nombreHabilidad;
    }

    public int getCantidadUsable() {
        return cantidadUsos;
    }

    public void setCantidadUsable(int cantidadUsable) {
        this.cantidadUsos = cantidadUsable;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return " Especialidad: " + nombreHabilidad + "\n "
                + "Veces utilizable: " + cantidadUsos + "\n "
                + "Descripcion: " + descripcion;
    }
  
}
