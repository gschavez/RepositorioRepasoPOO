package org.example;

public class Prestamo {
    private String fechaPrestamo;
    private String fechaDevolucion;
    private String codigo;
    private boolean activo;
    Libro libro;
    Persona persona;

    public Prestamo(String fechaPrestamo, String fechaDevolucion, Persona persona, Libro libro) {
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.persona = persona;
        this.libro = libro;
        this.activo = true;

        libro.prestar();  //llamamos al metodo prestar ademas del metodo de la clase persona
        persona.soliPrestamo(libro);
    }


    public void cerrarPrestamo(){
        activo = false;
        libro.devolver();
        System.out.println("Prestamo finalizado");
    }
}
