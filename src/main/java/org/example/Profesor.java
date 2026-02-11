package org.example;

public class Profesor extends Persona{

    private String facultad;
    private int antiguedad;
    public Profesor(String nombre, int id, String email, String facultad, int antiguedad) {
        super(nombre, id, email);
        this.antiguedad = antiguedad;
        this.facultad = facultad;
    }

    @Override
    public void soliPrestamo(Libro libro) {
        System.out.println("Maestro el libro" + libro.getTitulo());

    }
}
