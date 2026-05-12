package refined_abstraction;

import abstraction.Reporte;
import implementor.Exportador;

import java.util.ArrayList;
import java.util.List;

public class ReporteDetallado extends Reporte {

    public ReporteDetallado(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void generar(List<String> datos) {

        List<String> filas = new ArrayList<>();

        for (int i = 0; i < datos.size(); i++) {
            filas.add((i + 1) + ". " + datos.get(i));
        }

        exportador.exportar("Reporte Detallado", filas);
    }
}