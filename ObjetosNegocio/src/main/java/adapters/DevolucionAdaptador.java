package adapters;

import Entidades.Devolucion;
import dtos.DevolucionDTO;

import java.util.ArrayList;
import java.util.List;

public class DevolucionAdaptador {

    private DevolucionAdaptador() {
    }

    public static DevolucionDTO toDTO(Devolucion entity) {
        if (entity == null) {
            return null;
        }
        // Supuesto: DevolucionDTO(idMaterial, motivo, condicionMaterial)
        return new DevolucionDTO(
                entity.getIdMaterial(),
                entity.getMotivo(),
                entity.getCondicionMaterial()
        );
    }

    public static Devolucion toEntity(DevolucionDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Devolucion(
                dto.getIdDevolucion(),
                dto.getMotivo(),
                dto.getCondicionMaterial()
        );
    }

    public static List<DevolucionDTO> toDTOList(List<Devolucion> entities) {
        List<DevolucionDTO> dtos = new ArrayList<>();
        if (entities == null) {
            return dtos;
        }
        for (Devolucion entity : entities) {
            dtos.add(toDTO(entity));
        }
        return dtos;
    }

    public static List<Devolucion> toEntityList(List<DevolucionDTO> dtos) {
        List<Devolucion> entities = new ArrayList<>();
        if (dtos == null) {
            return entities;
        }
        for (DevolucionDTO dto : dtos) {
            entities.add(toEntity(dto));
        }
        return entities;
    }
}
