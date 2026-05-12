import abstraction.Reporte;
import concrete_implementor.ExportadorArchivo;
import concrete_implementor.ExportadorConsola;
import implementor.Exportador;
import refined_abstraction.ReporteDetallado;
import refined_abstraction.ReporteResumen;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> datos = Arrays.asList(
                "Venta Laptop",
                "Venta Mouse",
                "Venta Monitor",
                "Venta Teclado"
        );

        Exportador consola = new ExportadorConsola();
        Exportador archivo = new ExportadorArchivo();

        Reporte resumenConsola = new ReporteResumen(consola);

        resumenConsola.generar(datos);

        Reporte resumenArchivo = new ReporteResumen(archivo);

        resumenArchivo.generar(datos);

        Reporte detalladoConsola = new ReporteDetallado(consola);

        detalladoConsola.generar(datos);

        Reporte detalladoArchivo = new ReporteDetallado(archivo);

        detalladoArchivo.generar(datos);
    }
}