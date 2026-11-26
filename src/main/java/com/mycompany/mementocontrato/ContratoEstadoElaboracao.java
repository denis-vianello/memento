/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mementocontrato;

/**
 *
 * @author PICHAU
 */
public class ContratoEstadoElaboracao implements ContratoEstado {

    private ContratoEstadoElaboracao() {};

    private static ContratoEstadoElaboracao instance =
            new ContratoEstadoElaboracao();

    public static ContratoEstadoElaboracao getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Em elaboracao";
    }

}