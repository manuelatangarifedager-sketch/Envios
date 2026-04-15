package servicios;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import interfaces.IMostrable;
import modelos.*;

public class EnvioServicio {

    private static List<Envio> envios = new ArrayList<Envio>();

    public static String[] encabezados = new String[] {
        "Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"
    };

    public static Envio getEnvio(int posicion) {
        if (posicion >= 0 && posicion < envios.size()) {
            return envios.get(posicion);
        }
        return null;
    }

    public static void mostrar(JTable tbl) {

        String[][] datos = new String[envios.size()][encabezados.length];

        int fila = 0;
        for (Envio envio : envios) {
            int columna = 0;
            for (String dato : ((IMostrable) envio).getDatos()) {
                datos[fila][columna++] = dato;
            }
            fila++;
        }

        tbl.setModel(new DefaultTableModel(datos, encabezados));
    }

    public static Envio agregar(TipoEnvio tipo,
            String codigo,
            String cliente,
            double peso,
            double distancia) {

        Envio envio = null;

        switch (tipo) {
            case TERRESTRE:
                envio = new Terrestre(codigo, cliente, peso, distancia);
                break;
            case AEREO:
                envio = new Aereo(codigo, cliente, peso, distancia);
                break;
            case MARITIMO:
                envio = new Maritimo(codigo, cliente, peso, distancia);
                break;
        }

        envios.add(envio);
        return envio;
    }

    public static boolean eliminar(int posicion) {
        if (posicion >= 0 && posicion < envios.size()) {
            envios.remove(posicion);
            return true;
        }
        return false;
    }
}