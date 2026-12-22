package cl.ufro.isoft.parking;

public class AgreementDiscount {

    private static final int UMBRAL_COMPRAS = 20000;
    private static final int DESCUENTO_COMPRAS = 1000;

    public int apply(int tarifa, String convenio, int compras) {
        if (tarifa < 0) {
            throw new IllegalArgumentException("La tarifa no puede ser negativa");
        }
        if (compras < 0) {
            throw new IllegalArgumentException("El monto de compras no puede ser negativo");
        }

        int montoFinal = tarifa;

        if (convenio != null && !convenio.trim().isEmpty()) {
            switch (convenio) {
                case "STUDENT":
                    montoFinal = (tarifa * 70) / 100;
                    break;
                case "STAFF":
                    montoFinal = (tarifa * 50) / 100;
                    break;
                default:
                    throw new IllegalArgumentException("Convenio desconocido: " + convenio);
            }
        }

        if (compras >= UMBRAL_COMPRAS) {
            montoFinal -= DESCUENTO_COMPRAS;
        }

        return Math.max(0, montoFinal);
    }
}