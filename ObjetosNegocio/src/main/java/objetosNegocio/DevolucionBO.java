package objetosNegocio;

import Entidades.Devolucion;
import daos.DevolucionDAO;
import dtos.DevolucionDTO;
import excepciones.PersistenciaException;
import interfaces.IDevolucionBO;

public class DevolucionBO implements IDevolucionBO {
    private static DevolucionBO instancia;
    private static DevolucionDAO devolucionDAO;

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
        try{
            devolucionDAO = new DevolucionDAO();
            Devolucion devolucion = new Devolucion(idMaterial, motivo, condicion);
            return devolucionDAO.agregar(devolucion);
        }
        catch(PersistenciaException p){
            throw new PersistenciaException(p.getMessage());
        }
    }

    @Override
    public DevolucionDTO consultarDevolucion(int idMaterial) {
        return null;
    }
}
