/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller1;

/**
 *
 * @author Zaduke
 */
public class Estudiante {
    private String nombre;
    private int edad;
    private String curso;
    
    public Estudiante() {
        this.nombre = "Sin nombre";
        this.edad = 18;
        this.curso = "Sin curso";
    }
    
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.curso = "Sin curso";
    }
    
    public Estudiante(String nombre, int edad, String curso) {
        this(nombre, edad);
        this.curso = curso;
    }
    
    @Override
    public String toString() {
        return "Estudiante{nombre='" + nombre + "', edad=" + edad + ", curso='" + curso + "'}";
    }
}
