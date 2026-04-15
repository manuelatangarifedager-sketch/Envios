package modelos;

import interfaces.IMostrable;

public class Terrestre extends Envio implements IMostrable {

    public Terrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * 1500) + (getPeso() * 2000);
    }

    @Override
    public String[] getDatos() {
        return new String[] {
            "Terrestre",
            getCodigo(),
            getCliente(),
            formatear(getPeso()),
            formatear(getDistancia()),
            formatear(calcularTarifa())
        };
    }
}