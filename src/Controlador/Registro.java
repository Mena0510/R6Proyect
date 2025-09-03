
package Controlador;

import BD.Conexion;
import Modelo.Usuario;
import Modelo.Arma;
import Modelo.Habilidad;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class Registro {
//<editor-fold defaultstate="collapsed" desc="USUARIO">
    
    public boolean agregarUsuario(Usuario usuario){
        try{
            Connection cnx = Conexion.getConexion();
            
            String query = "INSERT INTO Usuario(apodo, nombre, escuadron, nacionalidad, organizacion, categoria, edad)VALUE(?,?,?,?,?,?,?) ";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, usuario.getApodo());
            stmt.setString(2, usuario.getNombreCompleto());
            stmt.setString(3, usuario.getEscuadron());
            stmt.setString(4, usuario.getNacionalidad());
            stmt.setString(5, usuario.getOrganizacion());
            stmt.setString(6, usuario.getCategoria());
            stmt.setInt(7, usuario.getEdad());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch(SQLException e){ 
            System.out.println("Error SQL - Agregar: " + e.toString());
            return false;
        } catch(Exception e){
            System.out.println("Error - Agregar: " + e.toString());
            return false;
        }
    }
    
    public boolean actualizarUsuario(Usuario usuario){
        try {
            Connection cnx = Conexion.getConexion();
            String query = "UPDATE usuario SET apodo=?, nombre=?, escuadron=?, " +
                           "nacionalidad=?, Organizacion=?, categoria=?, edad=? WHERE apodo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);

            stmt.setString(1, usuario.getApodo());
            stmt.setString(2, usuario.getNombreCompleto());
            stmt.setString(3, usuario.getEscuadron());
            stmt.setString(4, usuario.getNacionalidad());
            stmt.setString(5, usuario.getOrganizacion());
            stmt.setString(6, usuario.getCategoria());
            stmt.setInt(7, usuario.getEdad());
            stmt.setString(8, usuario.getApodo());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error SQL - Actualizar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Actualizar: " + e.toString());
            return false;
        }
    }
    
    public boolean eliminarUsuario(String apodo){
        try {

            Connection cnx = Conexion.getConexion();
            String query = "DELETE FROM usuario WHERE apodo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, apodo);
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch (SQLException e){
            System.out.println("Error SQL - Eliminar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Eliminar: " + e.toString());
            return false;
        }
    }
    
    public Usuario buscarUsuario(String apodo){
        Usuario usuario = new Usuario();
        try {
            
            Connection cnx = Conexion.getConexion();
            String query = "SELECT  apodo, nombre, escuadron, nacionalidad," +
                           "organizacion, categoria, edad FROM usuario WHERE apodo = ?" ;
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, apodo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                usuario.setApodo(rs.getString("apodo"));
                usuario.setNombreCompleto(rs.getString("Nombre"));
                usuario.setEscuadron(rs.getString("Escuadron"));
                usuario.setNacionalidad(rs.getString("Nacionalidad"));
                usuario.setOrganizacion(rs.getString("Organizacion"));
                usuario.setCategoria(rs.getString("Categoria"));
                usuario.setEdad(rs.getInt("Edad"));
            }
            rs.close();
            stmt.close();
            cnx.close();
        }catch (SQLException e){
            System.out.println("Error SQL - Buscar Usuario: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - Buscar Usuario: " + e.toString());
        }
        return usuario;
    }
    
    public ArrayList<Usuario> buscarListaUsuarios(){
        ArrayList<Usuario> listaUsuarios= new ArrayList<>();
        
        try {
            Connection cnx = Conexion.getConexion();
            String query = "SELECT  apodo, nombre, escuadron, nacionalidad," +
                           "organizacion, categoria, edad FROM usuario" ;
            PreparedStatement stmt = cnx.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setApodo(rs.getString("apodo"));
                usuario.setNombreCompleto(rs.getString("Nombre"));
                usuario.setEscuadron(rs.getString("Escuadron"));
                usuario.setNacionalidad(rs.getString("Nacionalidad"));
                usuario.setOrganizacion(rs.getString("Organizacion"));
                usuario.setCategoria(rs.getString("Categoria"));
                usuario.setEdad(rs.getInt("Edad"));
                listaUsuarios.add(usuario);
            }
            rs.close();
            stmt.close();
            cnx.close();
        }catch (SQLException e){
            System.out.println("Error SQL - buscarTodos: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - buscarTodos: " + e.toString());
        }        
        return listaUsuarios;
    }
//</editor-fold>
//<editor-fold defaultstate="collapsed" desc="ARMA">
    
    public boolean agregarArma(Arma arma){
        try{
            Connection cnx = Conexion.getConexion();
            
            String query = "INSERT INTO arma(Nombre, Tipo, Destruccion, Control, Daño, Cadencia, Municion, CapacidadMaxima, VelocidadRecarga, TiempoApuntado)VALUE(?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, arma.getNombre());
            stmt.setString(2, arma.getTipo());
            stmt.setString(3, arma.getDestruccion());
            stmt.setString(4, arma.getControl());
            stmt.setInt(5, arma.getDanno());
            stmt.setInt(6, arma.getCadencia());
            stmt.setInt(7, arma.getMunicion());
            stmt.setInt(8, arma.getCapacidadMax());
            stmt.setDouble(9, arma.getVelocidadRecarga());
            stmt.setDouble(10, arma.getTiempoApuntado());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch(SQLException e){
            System.out.println("Error SQL - Agregar: " + e.toString());
            return false;
        } catch(Exception e){
            System.out.println("Error - Agregar: " + e.toString());
            return false;
        }
    }
    
    public boolean actualizarArma(Arma arma){
        try {
            Connection cnx = Conexion.getConexion();
            String query = "UPDATE arma SET Nombre=?,Tipo=?, Destruccion=?, Control=?, Daño=?, Cadencia=?, Municion=?, CapacidadMaxima=?, VelocidadRecarga=?, TiempoApuntado=? WHERE Nombre = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, arma.getNombre());
            stmt.setString(2, arma.getTipo());
            stmt.setString(3, arma.getDestruccion());
            stmt.setString(4, arma.getControl());
            stmt.setInt(5, arma.getDanno());
            stmt.setInt(6, arma.getCadencia());
            stmt.setInt(7, arma.getMunicion());
            stmt.setInt(8, arma.getCapacidadMax());
            stmt.setDouble(9, arma.getVelocidadRecarga());
            stmt.setDouble(10, arma.getTiempoApuntado());
            stmt.setString(11, arma.getNombre());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch (SQLException e){
            System.out.println("Error SQL - Actualizar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Actualizar: " + e.toString());
            return false;
        }
    }
    
    public boolean eliminarArma(String nombre){
        try {
            Connection cnx = Conexion.getConexion();
            String query = "DELETE FROM arma WHERE nombre = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, nombre);
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch (SQLException e){
            System.out.println("Error SQL - Eliminar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Eliminar: " + e.toString());
            return false;
        }
    }
    
    public Arma buscarArma(String nombre){
        Arma arma = new Arma();
        try {
            Connection cnx = Conexion.getConexion();
            String query = "SELECT  Nombre, Tipo, Destruccion, Control, Daño, Cadencia, Municion, CapacidadMaxima, VelocidadRecarga, TiempoApuntado FROM arma WHERE nombre = ?" ;
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, nombre);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                arma.setNombre(rs.getString("Nombre"));
                arma.setTipo(rs.getString("Tipo"));
                arma.setDestruccion(rs.getString("Destruccion"));
                arma.setControl(rs.getString("Control"));
                arma.setDanno(rs.getInt("Daño"));
                arma.setCadencia(rs.getInt("Cadencia"));
                arma.setMunicion(rs.getInt("Municion"));
                arma.setCapacidadMax(rs.getInt("CapacidadMaxima"));
                arma.setVelocidadRecarga(rs.getDouble("VelocidadRecarga"));
                arma.setTiempoApuntado(rs.getDouble("TiempoApuntado"));
            }
            rs.close();
            stmt.close();
            cnx.close();
        }catch (SQLException e){
            System.out.println("Error SQL - Buscar Arma: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - Buscar Arma: " + e.toString());
        }
        return arma;
    }
    
    public ArrayList<Arma> buscarListaArmas() {
        ArrayList<Arma> listaArmas = new ArrayList<>();
        try {
            Connection cnx = Conexion.getConexion();
            String query = "SELECT Nombre, Tipo, Destruccion, Control, Daño, Cadencia, Municion, CapacidadMaxima, VelocidadRecarga, TiempoApuntado FROM Arma ";
            PreparedStatement stmt = cnx.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Arma arma = new Arma();
                arma.setNombre(rs.getString("Nombre"));
                arma.setTipo(rs.getString("Tipo"));
                arma.setDestruccion(rs.getString("Destruccion"));
                arma.setControl(rs.getString("Control"));
                arma.setDanno(rs.getInt("Daño"));
                arma.setCadencia(rs.getInt("Cadencia"));
                arma.setMunicion(rs.getInt("Municion"));
                arma.setCapacidadMax(rs.getInt("CapacidadMaxima"));
                arma.setVelocidadRecarga(rs.getDouble("VelocidadRecarga"));
                arma.setTiempoApuntado(rs.getDouble("TiempoApuntado"));
                listaArmas.add(arma);
            }
            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error SQL - buscarListaArmas: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - buscarListaArmas: " + e.toString());
        }
        return listaArmas;
    }
//</editor-fold> 
//<editor-fold defaultstate="collapsed" desc="HABILIDAD">
    
    public boolean agregarHabilidad(Habilidad hab){
        try{
            Connection cnx = Conexion.getConexion();
            String query = "INSERT INTO habilidad(Nombre, Descripcion, CantidadUsos)VALUE(?,?,?) ";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, hab.getNombreHabilidad());
            stmt.setString(2, hab.getDescripcion());
            stmt.setInt(3, hab.getCantidadUsable());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch(SQLException e){ 
            System.out.println("Error SQL - Agregar: " + e.toString());
            return false;
        } catch(Exception e){
            System.out.println("Error - Agregar: " + e.toString());
            return false;
        }
    }
    public boolean actualizarHabilidad(Habilidad hab){
        try {
            Connection cnx = Conexion.getConexion();
            String query = "UPDATE habilidad SET nombre = ?, descripcion = ?, CantidadUsos = ? WHERE nombre = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, hab.getNombreHabilidad());  
            stmt.setString(2, hab.getDescripcion());      
            stmt.setInt(3, hab.getCantidadUsable()); 
            stmt.setString(4, hab.getNombreHabilidad());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error SQL - Actualizar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Actualizar: " + e.toString());
            return false;
        }
    }
    public boolean eliminarHabilidad(String nombre){
        try {

            Connection cnx = Conexion.getConexion();
            String query = "DELETE FROM habilidad WHERE nombre = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, nombre);
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        }catch (SQLException e){
            System.out.println("Error SQL - Eliminar: " + e.toString());
            return false;
        } catch (Exception e) {
            System.out.println("Error - Eliminar: " + e.toString());
            return false;
        }
    }
    
    public Habilidad buscarHabilidad(String nombreH){
        Habilidad habilidad = new Habilidad();
        try {
            Connection cnx = Conexion.getConexion();
            String query = "SELECT Nombre, Descripcion, CantidadUsos FROM habilidad WHERE Nombre = ?" ;
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, nombreH);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                habilidad.setNombreHabilidad(rs.getString("Nombre"));
                habilidad.setDescripcion(rs.getString("Descripcion"));
                habilidad.setCantidadUsable(rs.getInt("CantidadUsos"));
            }
            rs.close();
            stmt.close();
            cnx.close();
        }catch (SQLException e){
            System.out.println("Error SQL - Buscar Usuario: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - Buscar Usuario: " + e.toString());
        }
        return habilidad;
    }
    
    public ArrayList<Habilidad> buscarListaHabilidad(){
        ArrayList<Habilidad> listaHabilidad = new ArrayList<>();

        try {
            Connection cnx = Conexion.getConexion();
            String query = "SELECT Nombre, Descripcion, CantidadUsos FROM habilidad";
            PreparedStatement stmt = cnx.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Habilidad hab = new Habilidad();
                hab.setNombreHabilidad(rs.getString("Nombre"));
                hab.setDescripcion(rs.getString("Descripcion"));
                hab.setCantidadUsable(rs.getInt("CantidadUsos"));
                listaHabilidad.add(hab);
            }
            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error SQL - buscarListaHabilidad: " + e.toString());
        } catch (Exception e) {
            System.out.println("Error - buscarListaHabilidad: " + e.toString());
        }        
        return listaHabilidad;
    }
//</editor-fold>
}