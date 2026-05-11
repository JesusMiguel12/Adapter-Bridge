import adaptee.LegacyPayLib;
import adapter.LegacyPayAdapter;
import client.Tienda;
import target.PasarelaPago;

public class main {
    public static void main(String[] args) {
        System.out.println( "Pagando");
        PasarelaPago pasarela = new PasarelaPago() {
            @Override
            public void procesarPago(double monto, String moneda) {
                System.out.println("[LOG] Procesando " + monto + " | " + moneda);
            }
        };
        Tienda tienda = new Tienda(pasarela);
        tienda.pago(200, "PEN");

        LegacyPayLib payLib = new LegacyPayLib();
        PasarelaPago pasarela1 = new LegacyPayAdapter(payLib);
        Tienda tienda1 = new Tienda(pasarela1);
        tienda1.pago(20, "PEN");
        tienda1.pago(5 , "PEN");

    }
}
