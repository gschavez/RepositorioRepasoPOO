package org.example;

import java.util.ArrayList;

public class Biblioteca {

    private String nombre;
    private String direccion;
    private ArrayList<Libro> listaLibros;
    private ArrayList<Prestamo> listaPrestamos;       //listas de libros y prestamos realiozados

    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        listaLibros = new ArrayList<>();
        listaPrestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        listaLibros.add(libro);
    }

    public Libro buscarLibro(String codigo) {        //bucle del filtro de busqueda
        for (Libro i : listaLibros) {
            if (i.getTitulo().equals(codigo)) {
                return i;
            }
        }
        return null;
    }

    public void prestarLibro(Persona persona, Libro libro,
                             String fechaPrestamo, String fechaDevolucion) { //metodo recibe parametros pre instanciados

        if (libro.isDisponible()) {
            Prestamo prestamo1 = new Prestamo(fechaPrestamo, fechaDevolucion, persona, libro);
            listaPrestamos.add(prestamo1);
            System.out.println("Libro prestado correctamente");
        } else {
            System.out.println("El libro no está disponible");
        }
    }
}