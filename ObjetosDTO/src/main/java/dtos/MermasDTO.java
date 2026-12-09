package dtos;

import java.util.List;

public class MermasDTO {
    private int idMermas;
    List<MaterialDTO> materiales;

    public MermasDTO() {
    }

    public MermasDTO(int idMermas, List<MaterialDTO> materiales) {
        this.idMermas = idMermas;
        this.materiales = materiales;
    }

    public int getIdMermas() {
        return idMermas;
    }

    public void setIdMermas(int idMermas) {
        this.idMermas = idMermas;
    }

    public List<MaterialDTO> getMateriales() {
        return materiales;
    }

    public void setMateriales(List<MaterialDTO> materiales) {
        this.materiales = materiales;
    }
}
