/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package test;
        


import com.mycompany.mementocontrato.Contrato;
import com.mycompany.mementocontrato.ContratoEstadoAssinado;
import com.mycompany.mementocontrato.ContratoEstadoCancelado;
import com.mycompany.mementocontrato.ContratoEstadoElaboracao;
import com.mycompany.mementocontrato.ContratoEstadoNegociacao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContratoTest {

    @Test
    void deveArmazenarEstados() {
        Contrato contrato = new Contrato();
        contrato.setEstado(ContratoEstadoElaboracao.getInstance());
        contrato.setEstado(ContratoEstadoNegociacao.getInstance());

        assertEquals(2, contrato.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Contrato contrato = new Contrato();
        contrato.setEstado(ContratoEstadoElaboracao.getInstance());
        contrato.setEstado(ContratoEstadoAssinado.getInstance());

        contrato.restauraEstado(0);

        assertEquals(ContratoEstadoElaboracao.getInstance(),
                contrato.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Contrato contrato = new Contrato();
        contrato.setEstado(ContratoEstadoElaboracao.getInstance());
        contrato.setEstado(ContratoEstadoNegociacao.getInstance());
        contrato.setEstado(ContratoEstadoAssinado.getInstance());
        contrato.setEstado(ContratoEstadoCancelado.getInstance());

        contrato.restauraEstado(2);

        assertEquals(ContratoEstadoAssinado.getInstance(),
                contrato.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Contrato contrato = new Contrato();
            contrato.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Indice invalido", e.getMessage());
        }
    }

}
