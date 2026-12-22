package cl.ufro.isoft.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AgreementDiscountTest {

    private AgreementDiscount descuento;

    @BeforeEach
    void configurar() {
        descuento = new AgreementDiscount();
    }

    @Test
    void testSinConvenioNuloOVacio() {
        assertEquals(2400, descuento.apply(2400, null, 0));
        assertEquals(2400, descuento.apply(2400, "", 0));
    }

    @Test
    void testConvenioEstudiante() {
        assertEquals(1680, descuento.apply(2400, "STUDENT", 0));
    }

    @Test
    void testConvenioFuncionario() {
        assertEquals(1200, descuento.apply(2400, "STAFF", 0));
    }

    @Test
    void testConvenioDescartaDecimales() {
        assertEquals(73, descuento.apply(105, "STUDENT", 0));
        assertEquals(52, descuento.apply(105, "STAFF", 0));
    }

    @Test
    void testDescuentoComprasAplicadoDespuesDelConvenio() {
        assertEquals(1400, descuento.apply(2400, null, 20000));
        assertEquals(2400, descuento.apply(2400, null, 19999));
        assertEquals(680, descuento.apply(2400, "STUDENT", 20000));
    }

    @Test
    void testMontoMinimoEsCero() {
        assertEquals(0, descuento.apply(1200, "STAFF", 25000));
    }

    @Test
    void testConvenioDesconocidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> descuento.apply(2400, "VIP", 0));
    }

    @Test
    void testTarifaNegativaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> descuento.apply(-100, "STUDENT", 0));
    }

    @Test
    void testComprasNegativasLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> descuento.apply(2400, null, -1));
    }
}