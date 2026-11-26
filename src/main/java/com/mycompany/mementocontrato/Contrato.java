/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mementocontrato;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PICHAU
 */


public class Contrato {

    private ContratoEstado estado;
    private List<ContratoEstado> memento = new ArrayList<ContratoEstado>();

    public ContratoEstado getEstado() {
        return this.estado;
    }

    public void setEstado(ContratoEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Indice invalido");
        }

        this.estado = this.memento.get(indice);
    }

    public List<ContratoEstado> getEstados() {
        return this.memento;
    }
}