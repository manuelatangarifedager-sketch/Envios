package modelos;

import interfaces.IMostrable;

public class Maritimo extends Envio implements IMostrable {

    public Maritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * 800) + (getPeso() * 1000);
    }

    @Override
    public String[] getDatos() {
        return new String[] {
            "Marítimo",
            getCodigo(),
            getCliente(),
            formatear(getPeso()),
            formatear(getDistancia()),
            formatear(calcularTarifa())
        };
    }
}