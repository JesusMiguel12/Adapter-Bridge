package concrete_implementor;

import implementor.Exportador;

import java.util.List;

public class ExportadorArchivo implements Exportador {

    @Override
    public void exportar(String titulo, List<String> filas) {

        System.out.println("[TXT] " + titulo);

        for (String fila : filas) {
            System.out.println(fila);
        }

        System.out.println();
    }
}