package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateTest {

    @Test
    public void testEstadoInicial() {
        Semaforo semaforo = new Semaforo();
        assertEquals("Vermelho - Pare!", semaforo.getCor());
    }

    @Test
    public void testCicloDoSemaforo() {
        Semaforo semaforo = new Semaforo();

        // Inicial: Vermelho -> Aciona -> Deve virar Verde
        semaforo.acionar();
        assertEquals("Verde - Siga!", semaforo.getCor());

        // Verde -> Aciona -> Deve virar Amarelo
        semaforo.acionar();
        assertEquals("Amarelo - Atenção!", semaforo.getCor());

        // Amarelo -> Aciona -> Deve voltar para Vermelho
        semaforo.acionar();
        assertEquals("Vermelho - Pare!", semaforo.getCor());
    }
}