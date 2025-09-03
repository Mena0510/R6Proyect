
package Modelo;

public class Usuario {

    protected String nombreCompleto;
    protected String apodo;
    protected String escuadron;
    protected String nacionalidad;
    protected String organizacion;
    protected String categoria;
    protected int edad;
 
    public Usuario() {
    }

    public Usuario(String nombreCompleto, String apodo, String escuadron, String nacionalidad, String organizacion, String categoria, int edad) {
        this.nombreCompleto = nombreCompleto;
        this.apodo = apodo;
        this.escuadron = escuadron;
        this.nacionalidad = nacionalidad;
        this.organizacion = organizacion;
        this.categoria = categoria != null ? categoria : "";
        this.edad = edad;
    }
    
    

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getApodo() {
        return apodo;
    }

    public void setApodo(String apodo) {
        this.apodo = apodo;
    }

    public String getEscuadron() {
        return escuadron;
    }

    public void setEscuadron(String escuadron) {
        this.escuadron = escuadron;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getOrganizacion() {
        return organizacion;
    }

    public void setOrganizacion(String organizacion) {
        this.organizacion = organizacion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Usuario{" + "nombreCompleto=" + nombreCompleto + ", apodo=" + apodo + ", escuadron=" + escuadron + ", nacionalidad=" + nacionalidad + ", organizacion=" + organizacion + ", categoria=" + categoria + ", edad=" + edad + '}';
    }
    
    public String infoUsuario() {
        return " Nombre Completo: " + nombreCompleto + "\n "
                + "Apodo: " + apodo + "\n "
                + "Escuadrón: " + escuadron + "\n "
                + "Nacionalidad: " + nacionalidad + "\n "
                + "Organización: " + organizacion + "\n "
                + "Edad: " + edad;
    }
}
