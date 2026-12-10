package daos;

import Entidades.Devolucion;
import almacen.Almacen;
import interfaces.IDevolucionDAO;

import java.util.List;

public class DevolucionDAO implements IDevolucionDAO {
    @Override
    public boolean agregar(Devolucion devolucion) {
        Devolucion almacenado = Almacen.agregarDevolucion(devolucion);
        return false;
    }

    @Override
    public Devolucion consultar(int idMaterial) {
        return null;
    }

    @Override
    public List<Devolucion> consultarTodas() {
        return List.of();
    }
}
