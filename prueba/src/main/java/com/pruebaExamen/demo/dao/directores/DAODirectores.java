package com.pruebaExamen.demo.dao.directores;

import com.pruebaExamen.demo.clases.Director;

import java.util.List;

public interface DAODirectores {

    List<Director> listaDirectores();
    Director addDirector(Director director);
    Director updateDirector(String nombreAnterior, Director director);
    String deleteDirector(String nombreDirector);
    Director buscarDirectorPorNombre(String nombreDirector);
}
