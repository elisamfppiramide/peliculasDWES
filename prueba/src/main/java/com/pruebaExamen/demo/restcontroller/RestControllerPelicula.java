package com.pruebaExamen.demo.restcontroller;

import com.pruebaExamen.demo.clases.Pelicula;
import com.pruebaExamen.demo.dao.DAOFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestControllerPelicula {

    @GetMapping("/api/peliculas")
    public List<Pelicula> listaPeliculas() {
        DAOFactory daoFactory = DAOFactory.getInstance();
        List<Pelicula> listaPeliculas = daoFactory.getDaoPeliculas().listaPeliculas();

        return listaPeliculas;
    }

    @PostMapping("/api/peliculas")
    public Pelicula addPelicula(@RequestBody Pelicula pelicula) {
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoPeliculas().addPelicula(pelicula);

        return pelicula;
    }

    //Mirar, estoy un poco liada
    @PutMapping("/api/peliculas/{titulo}")
    public Pelicula updatePelicula(@PathVariable String titulo, @RequestBody Pelicula pelicula) {
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoPeliculas().actualizarPelicula(titulo, pelicula);

        return pelicula;
    }

    @DeleteMapping("/api/peliculas/{titulo}")
    public String deletePelicula(@PathVariable String titulo) {
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoPeliculas().deletePelicula(titulo);
        return "Pelicula eliminada con éxito de la BBDD";
    }
}
