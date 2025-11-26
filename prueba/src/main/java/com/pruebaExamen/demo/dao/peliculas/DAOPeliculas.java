package com.pruebaExamen.demo.dao.peliculas;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.clases.Pelicula;

import java.util.List;

public interface DAOPeliculas {

    List<Pelicula> listaPeliculas();
    Pelicula addPelicula(Pelicula pelicula);
    Pelicula actualizarPelicula(String anterior, Pelicula peliculaNueva);
    String deletePelicula(String nombrePelicula);
}
