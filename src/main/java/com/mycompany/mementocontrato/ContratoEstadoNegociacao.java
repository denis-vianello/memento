/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mementocontrato;

/**
 *
 * @author PICHAU
 */
public class ContratoEstadoNegociacao implements ContratoEstado {

    private ContratoEstadoNegociacao() {};

    private static ContratoEstadoNegociacao instance =
            new ContratoEstadoNegociacao();

    public static ContratoEstadoNegociacao getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Em negociacao";
    }

}
