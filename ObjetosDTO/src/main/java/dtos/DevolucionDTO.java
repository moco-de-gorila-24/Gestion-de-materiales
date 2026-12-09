package dtos;

public class DevolucionDTO {
    private int idDevolucion;
    private String motivo;
    private String condicionMaterial;

    public DevolucionDTO(){
    }

    public DevolucionDTO(int idDevolucion, String motivo, String condicionMaterial) {
        this.idDevolucion = idDevolucion;
        this.motivo = motivo;
        this.condicionMaterial = condicionMaterial;
    }

    public int getIdDevolucion() {
        return idDevolucion;
    }

    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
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
}
