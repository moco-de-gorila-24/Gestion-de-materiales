package objetosNegocio;

import dtos.DevolucionDTO;
import interfaces.IDevolucionBO;

public class DevolucionBO implements IDevolucionBO {
    private static DevolucionBO instancia;

    private DevolucionBO(){

    }

    public static DevolucionBO getInstance(){
        if(instancia == null){
            instancia = new DevolucionBO();
        }
        return instancia;
    }

    @Override
    public boolean agregarDevolucion(int idMaterial, String motivo, String condicion) {
        return false;
    }

    @Override
    public DevolucionDTO consultarDevolucion(int idMaterial) {
        return null;
    }
}
