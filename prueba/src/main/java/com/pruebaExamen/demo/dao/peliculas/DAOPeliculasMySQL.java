package com.pruebaExamen.demo.dao.peliculas;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.clases.Pelicula;
import com.pruebaExamen.demo.conexion.DBConnector;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPeliculasMySQL implements  DAOPeliculas{
    @Override
    public List<Pelicula> listaPeliculas() {
        String query = "SELECT p.*, d.nombre AS nombreDirector, d.apellidos AS apellidosDirector FROM pelicula AS p JOIN director AS d ON p.director = d.nombre";
        List<Pelicula> listaPeliculas = new ArrayList<>();
        try {
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Director director = new Director(rs.getString("nombreDirector"), rs.getString("apellidosDirector"));
                Pelicula pelicula = new Pelicula(rs.getString("titulo"), rs.getString("genero"), rs.getInt("year"), director);
                listaPeliculas.add(pelicula);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return listaPeliculas;
    }

    @Override
    public Pelicula addPelicula(Pelicula pelicula) {
        String query= "INSERT INTO pelicula (titulo,genero,year, director) VALUES (?,?,?,?)";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);;
            ps.setString(1, pelicula.getTitulo());
            ps.setString(2, pelicula.getGenero());
            ps.setInt(3, pelicula.getYear());
            ps.setString(4, pelicula.getDirector().getNombre());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return pelicula;
    }

    @Override
    public Pelicula actualizarPelicula(String peliculaAnterior, Pelicula peliculaNueva) {
        String query = "UPDATE pelicula SET  titulo=?,genero=?,year=?, director=? WHERE titulo = ?";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ps.setString(1, peliculaNueva.getTitulo());
            ps.setString(2, peliculaNueva.getGenero());
            ps.setInt(3, peliculaNueva.getYear());
            ps.setString(4, peliculaNueva.getDirector().getNombre());
            ps.setString(5, peliculaAnterior);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return peliculaNueva;
    }

    @Override
    public String deletePelicula(String nombrePelicula) {
        String query  = "DELETE FROM pelicula WHERE titulo = ?";
        try{
            PreparedStatement ps = DBConnector.getInstance().prepareStatement(query);
            ps.setString(1, nombrePelicula);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return "";
    }
}
