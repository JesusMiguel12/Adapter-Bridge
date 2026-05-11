package client;

import target.PasarelaPago;

public class Tienda {
    private final PasarelaPago pasarela;

    public Tienda(PasarelaPago pasarela) {
        this.pasarela = pasarela;
    }

    public void pago(double monto, String moneda){
        System.out.println("[Tienda] Recibiendo " + monto + " | " + moneda);
        pasarela.procesarPago(monto, moneda);
    }

}
