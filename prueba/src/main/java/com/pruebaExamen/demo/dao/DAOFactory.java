package com.pruebaExamen.demo.dao;

import com.pruebaExamen.demo.dao.directores.DAODirectores;
import com.pruebaExamen.demo.dao.directores.DAODirectoresMySQL;
import com.pruebaExamen.demo.dao.peliculas.DAOPeliculas;
import com.pruebaExamen.demo.dao.peliculas.DAOPeliculasMySQL;

public class DAOFactory {
    private static DAOFactory daoFactory;
    private DAODirectores daoDirectores;
    private DAOPeliculas daoPeliculas;
    private DAOFactory(){}


    public static DAOFactory getInstance(){
        if(daoFactory == null){
            daoFactory = new DAOFactory();
        }
        return daoFactory;
    }

    public DAODirectores getDaoDirectores(){
        if(this.daoDirectores == null){
            this.daoDirectores = new DAODirectoresMySQL();
        }
        return this.daoDirectores;
    }

    public DAOPeliculas getDaoPeliculas(){
        if(this.daoPeliculas == null){
            this.daoPeliculas = new DAOPeliculasMySQL();
        }
        return this.daoPeliculas;
    }
}
