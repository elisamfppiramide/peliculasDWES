package com.pruebaExamen.demo.clases;

public class Pelicula {
    private String titulo;
    private String genero;
    private int year;
    private Director director;

    public Pelicula(String titulo, String genero, int year, Director director) {
        this.titulo = titulo;
        this.genero = genero;
        this.year = year;
        this.director = director;
    }

    public Pelicula(){}

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }
}
