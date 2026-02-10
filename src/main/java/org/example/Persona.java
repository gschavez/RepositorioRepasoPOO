package org.example;

public class Persona {
    private String name;
    private int edad;
    private String genero;

    public Persona() {
    }

    public Persona(String genero, int edad, String name) {
        this.genero = genero;
        this.edad = edad;
        this.name = name;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "edad=" + edad +
                ", name='" + name + '\'' +
                ", genero='" + genero + '\'' +
                '}';
    }

    public int calcularPasos(){
        return 0;
    }
    public double calcularSalario(){
        return 0.0;
    }
}


