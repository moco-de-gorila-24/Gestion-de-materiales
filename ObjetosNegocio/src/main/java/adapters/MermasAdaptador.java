package adapters;

import Entidades.Mermas;
import dtos.MaterialDTO;
import dtos.MermasDTO;

import java.util.ArrayList;
import java.util.List;

public class MermasAdaptador {

    private MermasAdaptador() {
    }

    public static MermasDTO toDTO(Mermas entity) {
        if (entity == null) {
            return null;
        }
        return new MermasDTO();
    }

    public static Mermas toEntity(MermasDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Mermas(dto.getIdMermas());
    }

    public static Mermas toEntity(MaterialDTO materialDTO) {
        if (materialDTO == null) {
            return null;
        }
        return new Mermas(materialDTO.getIdMaterial());
    }

    public static List<MermasDTO> toDTOList(List<Mermas> entities) {
        List<MermasDTO> dtos = new ArrayList<>();
        if (entities == null) {
            return dtos;
        }
        for (Mermas entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public static List<Mermas> toEntityList(List<MermasDTO> dtos) {
        List<Mermas> entities = new ArrayList<>();
        if (dtos == null) {
            return entities;
        }
        for (MermasDTO dto : dtos) {
            entities.add(toEntity(dto));
        }
        return entities;
    }
}
