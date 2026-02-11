package org.example;

public class Main {

    public static void main(String[] args) {

        Biblioteca b = new Biblioteca("Biblioteca Central", "Universidad"); //crear primer objeto

        Libro libro1 = new Libro("1984", "George Orwell", "L001");   //instanciar objeto de la clase libro

        Estudiante estudiante1 = new Estudiante(
                "Stiven",
                123,
                "stiven@uni.edu",
                "Ingenieria",
                5

        );

        b.agregarLibro(libro1);    //agregamos el objeto creado a una lista por medio del metodo
        b.prestarLibro(estudiante1, libro1, "10/02/2026", "17/02/2026");

        b.agregarLibro(libro1);

        estudiante1.soliPrestamo(libro1);   // ← prueba del polimorfismo
        b.prestarLibro(estudiante1, libro1, "10/02/2026", "17/02/2026");

        //se realiza el pedido dos veces para que se compruebe que el prestamo si se esta haciando y que en la segunda vuela este ya no esta disponible

    }
}