/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.riwicodeup.domain;

import java.util.List;


/**
 *
 * @author Coder
 */
public class Estudiante {
    private  String id;
    private String nombre;
    private int edad;
    private List<Nota> notas;

    public Estudiante(String id, String nombre, int edad, List<Nota> notas) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public List<Nota> getNotas() {
        return notas;
    }

    public void setNotas(List<Nota> notas) {
        this.notas = notas;
    }

    
/*
    // Calcula el promedio de las tres notas
    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
        
    }

// Devuelve la nota más alta
    public double notaMaxima() {
        return Math.max(nota1, Math.max(nota2, nota3));
    }

// Indica si el estudiante está aprobado (promedio >= 3.0)
    public boolean estaAprobado() {
        return calcularPromedio() >= 3.0;
    }
*/
}
