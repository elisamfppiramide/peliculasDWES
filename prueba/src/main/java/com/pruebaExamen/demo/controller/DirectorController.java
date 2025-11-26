package com.pruebaExamen.demo.controller;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.dao.DAOFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DirectorController {

    @GetMapping("/listaDirectores")
    public String listaDirectores(Model model){
        DAOFactory daoFactory = DAOFactory.getInstance();
        List<Director> directores = daoFactory.getDaoDirectores().listaDirectores();
        model.addAttribute("directores",directores);

        return "listaDirectores";
    }

    @GetMapping("/addDirector")
    public String addDirector(Model model){
        model.addAttribute("director", new Director());

        return "addDirector";
    }

    @PostMapping("/guardarDirector")
    public String guardarDirector(Director director){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().addDirector(director);

        return "redirect:/listaDirectores";
    }

    @PostMapping("/updateDirector/{nombre}")
    public String actualizarDirector(@PathVariable String nombre, @ModelAttribute Director director){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().updateDirector(nombre, director);

        return "redirect:/listaDirectores";
    }

    @PostMapping("/deleteDirector/{nombre}")
    public String eliminarDirector(@PathVariable String nombre){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().deleteDirector(nombre);

        return "redirect:/listaDirectores";
    }


}
