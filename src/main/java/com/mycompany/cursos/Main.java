/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cursos;

/**
 *
 * @author Sergio Aboytia
 */
public class Main {
    
    public static void main(String[] args) {
        Notificar cursoExcel = new Notificar("Excel");
        Notificar cursoFiscal = new Notificar("Fiscal");

        Observador juan = new Observador("Luz");
        Observador maria = new Observador("Rey");

        cursoExcel.agregar(juan);
        cursoExcel.agregar(maria);
        cursoFiscal.agregar(maria);

        cursoExcel.nuevoGrupo();   // Notifica a Juan y María
        cursoFiscal.nuevoGrupo();  // Notifica solo a María
    }
    
}
