
package Modelo;

public class Operador extends Usuario {
    private String rol;
    private int salud;
    private int velocidad;
    private int dificultad;
     
    public Operador() {
    }

    public Operador(String rol, int salud, int velocidad, int dificultad, String nombreCompleto, String apodo, String escuadron, String nacionalidad, String organizacion, String categoria, int edad) {
        super(nombreCompleto, apodo, escuadron, nacionalidad, organizacion, categoria, edad);
        this.rol = rol;
        this.salud = salud;
        this.velocidad = velocidad;
        this.dificultad = dificultad;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getSalud() {
        return salud;
    }

    public void setSalud(int salud) {
        this.salud = salud;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getDificultad() {
        return dificultad;
    }

    public void setDificultad(int dificultad) {
        this.dificultad = dificultad;
    }

    @Override
    public String toString() {
        return "Atacante{" + "rol=" + rol + ", salud=" + salud + ", velocidad=" + velocidad + ", dificultad=" + dificultad + '}';
    }

    public String infoOperador() {
        return "\n Rol: " + rol + "\n "
                + "Salud: " + salud + "\n "
                + "Velocidad: " + velocidad + "\n "
                + "Dificultad: " + dificultad;
    }

}

