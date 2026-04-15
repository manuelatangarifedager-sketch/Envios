package modelos;

import interfaces.IMostrable;

public class Aereo extends Envio implements IMostrable {

    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * 5000) + (getPeso() * 4000);
    }

    @Override
    public String[] getDatos() {
        return new String[] {
            "Aéreo",
            getCodigo(),
            getCliente(),
            formatear(getPeso()),
            formatear(getDistancia()),
            formatear(calcularTarifa())
        };
    }
}