
package Modelo;

public class Estadistica{

    protected String destruccion;
    protected String control;
    protected int danno;
    protected int cadencia;
    protected int municion;
    protected int capacidadMax;
    protected double velocidadRecarga;
    protected double tiempoApuntado;
 
    public Estadistica() {
    }

    public Estadistica(String destruccion, String control, int danno, int cadencia, int municion, int capacidadMax, double velocidadRecarga, double tiempoApuntado) {
        this.destruccion = destruccion;
        this.control = control;
        this.danno = danno;
        this.cadencia = cadencia;
        this.municion = municion;
        this.capacidadMax = capacidadMax;
        this.velocidadRecarga = velocidadRecarga;
        this.tiempoApuntado = tiempoApuntado;
    }
   
    public String getDestruccion() {
        return destruccion;
    }

    public void setDestruccion(String destruccion) {
        this.destruccion = destruccion;
    }

    public String getControl() {
        return control;
    }

    public void setControl(String control) {
        this.control = control;
    }

    public int getDanno() {
        return danno;
    }

    public void setDanno(int danno) {
        this.danno = danno;
    }

    public int getCadencia() {
        return cadencia;
    }

    public void setCadencia(int cadencia) {
        this.cadencia = cadencia;
    }

    public int getMunicion() {
        return municion;
    }

    public void setMunicion(int municion) {
        this.municion = municion;
    }

    public int getCapacidadMax() {
        return capacidadMax;
    }

    public void setCapacidadMax(int capacidadMax) {
        this.capacidadMax = capacidadMax;
    }

    public double getVelocidadRecarga() {
        return velocidadRecarga;
    }

    public void setVelocidadRecarga(double velocidadRecarga) {
        this.velocidadRecarga = velocidadRecarga;
    }

    public double getTiempoApuntado() {
        return tiempoApuntado;
    }

    public void setTiempoApuntado(double tiempoApuntado) {
        this.tiempoApuntado = tiempoApuntado;
    }
  
    public String infoEquipamiento() {
        return "\n Destruccion: " + destruccion + "\n "
                + "Control: " + control + "\n "
                + "Daño: " + danno + "\n "
                + "Cadencia: " + cadencia + "RPM\n "
                + "Municion: " + municion + " + 1\n "
                + "Municion Maxima: " + capacidadMax + "\n "
                + "Velocidad de Recarga: " + velocidadRecarga + "seg\n "
                + "Tiempo de Apuntado: " + tiempoApuntado + "seg";
    }
    
    public int calcularDanno(int tiempo) {
        double minutos = tiempo / 60.0;
        return (int) (danno * (cadencia / 60.0) * minutos);
    }

    public int balasGastadas(int tiempo) {
        double disparosPorSegundo = cadencia / 60.0;
        return (int) (disparosPorSegundo * tiempo);
    }

    public int balasRestantes(int tiempo) {
        int balasGastadas = balasGastadas(tiempo);
        int balasRestantes = capacidadMax - balasGastadas;
        return Math.max(balasRestantes, 0);
    }
}
