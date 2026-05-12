package adapter;

import adaptee.LegacyPayLib;
import target.PasarelaPago;

public class LegacyPayAdapter implements PasarelaPago {
    private final LegacyPayLib payLib;

    public LegacyPayAdapter(LegacyPayLib payLib) {
        this.payLib = payLib;
    }


    @Override
    public void procesarPago(double monto, String moneda) {
        System.out.println("[Adaptador] " + monto + " | " + moneda + " -> " + (int) (monto * 100) + " centavos");
    }
}
