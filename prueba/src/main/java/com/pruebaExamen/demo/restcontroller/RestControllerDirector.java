package com.pruebaExamen.demo.restcontroller;

import com.pruebaExamen.demo.clases.Director;
import com.pruebaExamen.demo.dao.DAOFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestControllerDirector {

    @GetMapping("/api/directores")
    public List<Director> listaDirectores(){
        DAOFactory daoFactory = DAOFactory.getInstance();
        List<Director> listaDirectores = daoFactory.getDaoDirectores().listaDirectores();
        return listaDirectores;
    }

    @PostMapping("/api/directores")
    public Director addDirector(@RequestBody Director director){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().addDirector(director);
        return director;
    }

    @PutMapping("/api/directores/{nombre}")
    public Director updateDirector(@PathVariable String nombre, @RequestBody Director director){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().updateDirector(nombre, director);
        return director;
    }

    @DeleteMapping("/api/directores/{nombre}")
    public String deleteDirector(@PathVariable String nombre){
        DAOFactory daoFactory = DAOFactory.getInstance();
        daoFactory.getDaoDirectores().deleteDirector(nombre);

        return "Usuario eliminado correctamente de la BBDD";
    }
}
