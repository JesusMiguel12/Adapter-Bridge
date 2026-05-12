package refined_abstraction;

import abstraction.Reporte;
import implementor.Exportador;

import java.util.ArrayList;
import java.util.List;

public class ReporteResumen extends Reporte {

    public ReporteResumen(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void generar(List<String> datos) {

        List<String> filas = new ArrayList<>();

        filas.add("Total registros: " + datos.size());

        if (!datos.isEmpty()) {
            filas.add("Primero: " + datos.get(0));
            filas.add("Último: " + datos.get(datos.size() - 1));
        }

        exportador.exportar("Reporte Resumen", filas);
    }
}