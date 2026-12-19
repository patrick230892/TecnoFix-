package cl.duoc.tecnofix.model;

public abstract class Dispositivo implements Diagnosticable {
    private String codigo;
    private String marca;
    private String modelo;
    private String falla;
    private EstadoDispositivo estado;
    private int costoEstimado;
    private String detalleExtra;
    private String rutCliente;

    public Dispositivo(String codigo, String marca, String modelo, String falla,
                       EstadoDispositivo estado, int costoEstimado, String detalleExtra, String rutCliente) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.falla = falla;
        this.estado = estado;
        this.costoEstimado = costoEstimado;
        this.detalleExtra = detalleExtra;
        this.rutCliente = rutCliente;
    }

    public abstract String getTipo();

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getFalla() { return falla; }
    public void setFalla(String falla) { this.falla = falla; }

    public EstadoDispositivo getEstado() { return estado; }
    public void setEstado(EstadoDispositivo estado) { this.estado = estado; }

    public int getCostoEstimado() { return costoEstimado; }
    public void setCostoEstimado(int costoEstimado) { this.costoEstimado = costoEstimado; }

    public String getDetalleExtra() { return detalleExtra; }
    public void setDetalleExtra(String detalleExtra) { this.detalleExtra = detalleExtra; }

    public String getRutCliente() { return rutCliente; }
    public void setRutCliente(String rutCliente) { this.rutCliente = rutCliente; }
}