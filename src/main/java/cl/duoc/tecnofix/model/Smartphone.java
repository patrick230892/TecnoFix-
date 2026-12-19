package cl.duoc.tecnofix.model;

public class Smartphone extends Dispositivo {
    public Smartphone(String codigo, String marca, String modelo, String falla,
                      EstadoDispositivo estado, int costoEstimado, String detalleExtra, String rutCliente) {
        super(codigo, marca, modelo, falla, estado, costoEstimado, detalleExtra, rutCliente);
    }

    @Override
    public String getTipo() {
        return "SMARTPHONE";
    }

    @Override
    public String generarResumenDiagnostico() {
        return "[Smartphone] " + getMarca() + " " + getModelo() + " - Falla: " + getFalla();
    }
}