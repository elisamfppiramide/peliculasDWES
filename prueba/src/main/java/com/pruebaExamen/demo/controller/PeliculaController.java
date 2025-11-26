package com.pruebaExamen.demo.controller;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.clases.Pelicula;
import com.pruebaExamen.demo.dao.DAOFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PeliculaController {

    @GetMapping("/listaPeliculas")
    public String listaPeliculas(Model model){
        DAOFactory daoFactory = DAOFactory.getInstance();
        List<Pelicula> peliculas = daoFactory.getDaoPeliculas().listaPeliculas();
        List<Director> directores = daoFactory.getDaoDirectores().listaDirectores();
        model.addAttribute("directores", directores);
        model.addAttribute("peliculas",peliculas);

        return "listaPeliculas";
    }

    @GetMapping("/addPelicula")
    public String addPelicula(Model model){
        model.addAttribute("pelicula",new Pelicula());
        List<Director> directores = DAOFactory.getInstance().getDaoDirectores().listaDirectores();
        model.addAttribute("directores", directores);

        return "addPelicula";
    }

    @PostMapping("/guardarPelicula")
    public String guardarPelicula(Pelicula pelicula, @RequestParam("directorNombre") String directorNombre){
        Director director = DAOFactory.getInstance().getDaoDirectores().buscarDirectorPorNombre(directorNombre);
        pelicula.setDirector(director);
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoPeliculas().addPelicula(pelicula);
        return "redirect:/listaPeliculas";
    }

    @PostMapping("/updatePelicula/{titulo}")
    public String updatePelicula(@PathVariable String titulo,
                                 @RequestParam String tituloNuevo,
                                 @RequestParam String genero,
                                 @RequestParam int year,
                                 @RequestParam String directorNombre) {

        DAOFactory daoFactory = DAOFactory.getInstance();
        Director director = daoFactory.getDaoDirectores().buscarDirectorPorNombre(directorNombre);
        Pelicula peliculaActualizada = new Pelicula(tituloNuevo, genero, year, director);
        daoFactory.getDaoPeliculas().actualizarPelicula(titulo, peliculaActualizada);

        return "redirect:/listaPeliculas";
    }

    @PostMapping("/deletePelicula/{titulo}")
    public String deletePelicula(@PathVariable String titulo){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoPeliculas().deletePelicula(titulo);

        return "redirect:/listaPeliculas";
    }
}
