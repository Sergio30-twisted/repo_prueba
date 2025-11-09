/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cursos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sergio Aboytia
 */
public class Observable {
    
    private List<Observador> observadores = new ArrayList<>();

    public void agregar(Observador o) {
        observadores.add(o);
    }

    public void eliminar(Observador o) {
        observadores.remove(o);
    }

    public void notificar(String mensaje) {
        for (Observador o : observadores) {
            o.update(mensaje);
        }
    }
    
}
