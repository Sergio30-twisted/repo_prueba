/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cursos;

/**
 *
 * @author Sergio Aboytia
 */
public class Observador {
    
    private String nombre;

    public Observador(String nombre) {
        this.nombre = nombre;
    }

    public void update(String mensaje) {
        System.out.println("[" + nombre + "] recibió un correo: " + mensaje);
    }
    
    
}
