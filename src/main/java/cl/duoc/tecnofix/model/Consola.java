package cl.duoc.tecnofix.model;

public class Consola extends Dispositivo {
    public Consola(String codigo, String marca, String modelo, String falla,
                   EstadoDispositivo estado, int costoEstimado, String detalleExtra, String rutCliente) {
        super(codigo, marca, modelo, falla, estado, costoEstimado, detalleExtra, rutCliente);
    }

    @Override
    public String getTipo() {
        return "CONSOLA";
    }

    @Override
    public String generarResumenDiagnostico() {
        return "[Consola] " + getMarca() + " " + getModelo() + " - Falla: " + getFalla();
    }
}