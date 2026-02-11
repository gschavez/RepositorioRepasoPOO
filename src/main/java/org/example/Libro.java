package org.example;

public class Libro {

    private String titulo;
    private String autor;
    private String codigo;
    private boolean disponible;

    public Libro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = true;
    }

    public void prestar(){
        disponible = false;
    }

    public void devolver(){
        disponible = true;
    }

    public String mostrarInfo(){
        return "Titulo: " + titulo + " Codigo: " + codigo + " Autor: " + autor;
    }

    public String getTitulo(){
        return titulo;
    }

    public boolean isDisponible(){
        return disponible;
    }
}
