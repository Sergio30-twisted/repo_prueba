/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cursos;

/**
 *
 * @author Sergio Aboytia
 */
public class Notificar extends Observable{
    
    private String curso;

    public Notificar(String curso) {
        this.curso = curso;
    }

    public void nuevoGrupo() {
        notificar("Se abrió un nuevo grupo del curso: " + curso);
    }
    
}
