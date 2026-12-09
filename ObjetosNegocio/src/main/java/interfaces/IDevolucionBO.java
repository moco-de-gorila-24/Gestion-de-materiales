package interfaces;

import dtos.DevolucionDTO;

public interface IDevolucionBO {
    public boolean agregarDevolucion(int idMaterial, String motivo, String condicion);
    public DevolucionDTO consultarDevolucion(int idMaterial);
}
