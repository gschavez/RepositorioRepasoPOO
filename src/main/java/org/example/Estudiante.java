package org.example;

public class Estudiante extends Persona {

    private String carrera;
    private int semestre;
    public Estudiante(String nombre, int id, String email, String carrera, int semestre) {
        super(nombre, id, email);     //llamamos los datos de la clase super
        this.carrera = carrera;
        this.semestre = semestre;
    }


    @Override
    public void soliPrestamo(Libro libro) { //sobreescribimos el metodo
        System.out.println("Estudiante solicita el libro" + libro.getTitulo());

    }
}
