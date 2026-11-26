/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mementocontrato;

/**
 *
 * @author PICHAU
 */
public class ContratoEstadoAssinado implements ContratoEstado {

    private ContratoEstadoAssinado() {};

    private static ContratoEstadoAssinado instance =
            new ContratoEstadoAssinado();

    public static ContratoEstadoAssinado getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Assinado";
    }

}
