
package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PenaltyCalculatorTest {

    private PenaltyCalculator calculadora;

    @BeforeEach
    void configurar() {
        calculadora = new PenaltyCalculator();
    }

    @Test
    void sinExcesoDeMinutosRetornaCero() {
        assertEquals(0, calculadora.calculate(0, false, false));
        assertEquals(0, calculadora.calculate(0, true, true));
    }

    @Test
    void excesoEnZonaReservadaAplicaRecargoDeDiezMil() {
        assertEquals(15000, calculadora.calculate(30, false, true));
    }

    @Test
    void zonaReservadaTienePrioridadSobreReincidente() {
        assertEquals(15000, calculadora.calculate(30, true, true));
    }

    @Test
    void reincidenteSinZonaReservadaAplicaRecargoDeCuatroMil() {
        assertEquals(9000, calculadora.calculate(30, true, false));
    }

    @Test
    void excesoMenorOIgualA60SinRecargosRetornaBase() {
        assertEquals(5000, calculadora.calculate(30, false, false));
        assertEquals(5000, calculadora.calculate(60, false, false));
    }

    @Test
    void cicloSalePorExcesoDeMinutos() {
        assertEquals(8000, calculadora.calculate(120, false, false));
        assertEquals(14000, calculadora.calculate(181, false, false));
    }

    @Test
    void cicloSalePorTopeDeMultaDeVeinteMil() {
        assertEquals(20000, calculadora.calculate(600, false, false));
        assertEquals(30000, calculadora.calculate(600, false, true));
        assertEquals(24000, calculadora.calculate(600, true, false));
    }
}