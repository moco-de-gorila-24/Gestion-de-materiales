package Entidades;

public class Devolucion {
    private int idDevolcion;
    private String motivo;
    private String condicionMaterial;

    public Devolucion() {
    }

    public Devolucion(int idMaterial, String motivo, String condicionMaterial) {
        this.idDevolcion = idMaterial;
        this.motivo = motivo;
        this.condicionMaterial = condicionMaterial;
    }

    public int getIdMaterial() {
        return idDevolcion;
    }

    public void setIdMaterial(int idMaterial) {
        this.idDevolcion = idMaterial;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getCondicionMaterial() {
        return condicionMaterial;
    }

    public void setCondicionMaterial(String condicionMaterial) {
        this.condicionMaterial = condicionMaterial;
    }

    @Override
    public String toString() {
        return "Devolucion{idMaterial=" + idDevolcion
                + ", motivo=" + motivo
                + ", condicionMaterial=" + condicionMaterial + "}";
    }
}