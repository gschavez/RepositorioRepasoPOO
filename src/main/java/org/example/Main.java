package org.example;
public class Main {
    public static void main(String[] args){
        //crear persona desde el constructor vacio

        Persona persona1 = new Persona();

        persona1.setEdad(19);
        persona1.setName("Stiven");
        persona1.setGenero("Masculino");

        //Crear persona con constructor con todos los parametros

        Persona persona2 = new Persona("femenino", 19, "sara");

        System.out.println(persona1.toString());
        System.out.println(persona2.toString());
    }



}