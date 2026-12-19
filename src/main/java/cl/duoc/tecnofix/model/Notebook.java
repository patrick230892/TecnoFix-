package cl.duoc.tecnofix.model;

public class Notebook extends Dispositivo {
    public Notebook(String codigo, String marca, String modelo, String falla,
                    EstadoDispositivo estado, int costoEstimado, String detalleExtra, String rutCliente) {
        super(codigo, marca, modelo, falla, estado, costoEstimado, detalleExtra, rutCliente);
    }

    @Override
    public String getTipo() {
        return "NOTEBOOK";
    }

    @Override
    public String generarResumenDiagnostico() {
        return "[Notebook] " + getMarca() + " " + getModelo() + " - Falla: " + getFalla();
    }
}