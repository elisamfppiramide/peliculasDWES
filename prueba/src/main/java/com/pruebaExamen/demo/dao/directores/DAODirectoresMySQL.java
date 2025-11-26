package com.pruebaExamen.demo.dao.directores;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.conexion.DBConnector;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAODirectoresMySQL implements DAODirectores{
    @Override
    public List<Director> listaDirectores() {
        String query = "SELECT * FROM director";
        List<Director> listaDirectores = new ArrayList<>();
        try {
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Director director = new Director(rs.getString("nombre"), rs.getString("apellidos"));
                listaDirectores.add(director);
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        }

        return listaDirectores;
    }

    @Override
    public Director addDirector(Director director) {
        String query = "INSERT INTO director (nombre, apellidos) VALUES (?, ?)";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ps.setString(1, director.getNombre());
            ps.setString(2, director.getApellidos());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }

        return director;
    }

    @Override
    public Director updateDirector(String nombreAnterior, Director director) {
        String query = "UPDATE director set nombre = ?, apellidos = ? WHERE nombre = ?";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ps.setString(1, director.getNombre());
            ps.setString(2, director.getApellidos());
            ps.setString(3, nombreAnterior);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return director;
    }

    @Override
    public String deleteDirector(String nombreDirector) {
        String query = "DELETE FROM director WHERE nombre = ?";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ps.setString(1, nombreDirector);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return "";
    }

    @Override
    public Director buscarDirectorPorNombre(String nombreDirector) {
        String query = "select * from director where nombre = ?";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
           ps.setString(1, nombreDirector);
           ResultSet rs = ps.executeQuery();

           if(rs.next()){
               return new Director(rs.getString("nombre"), rs.getString("apellidos"));
           }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
