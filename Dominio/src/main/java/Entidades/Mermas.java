package Entidades;

public class Mermas {
    private int idMermas;
    Material material;
    public Mermas() {
    }

    public Mermas(int idMaterial) {
        this.idMermas = idMaterial;
    }

    public int getIdMaterial() {
        return idMermas;
    }

    public void setIdMaterial(int idMaterial) {
        this.idMermas = idMaterial;
    }

    @Override
    public String toString() {
        return "Mermas{idMaterial=" + idMermas + "}";
    }
}