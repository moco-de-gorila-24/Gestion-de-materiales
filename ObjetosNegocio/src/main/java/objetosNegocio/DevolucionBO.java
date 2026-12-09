package objetosNegocio;

import dtos.DevolucionDTO;
import interfaces.IDevolucionBO;

public class DevolucionBO implements IDevolucionBO {
    @Override
    public boolean agregarDevolucion(int idMaterial, String motivo, String condicion) {
        return false;
    }

    @Override
    public DevolucionDTO consultarDevolucion(int idMaterial) {
        return null;
    }
}
