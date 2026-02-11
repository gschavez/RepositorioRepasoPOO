package org.example;

public abstract class Persona {     //clase abstracta para definir roles de estudiante y profesor
    private String nombre;
    private int id;
    private String email;

    public Persona(String nombre, int id, String email) {
        this.nombre = nombre;
        this.id = id;
        this.email = email;
    }

    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre + " Id: " + id + " Email: " + email);
    }

    public abstract void soliPrestamo(Libro libro);  //metodo abstracto para el prestamo del libro
}




