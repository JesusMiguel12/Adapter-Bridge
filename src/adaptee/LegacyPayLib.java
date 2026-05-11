package adaptee;

public class LegacyPayLib {
    public void realizarTransaccion(int centavos, String codigoDivisa){
        System.out.println("Procesando pago en LegacyPayLib - " + centavos + " centavos | Divisa" + codigoDivisa);
    }
}
