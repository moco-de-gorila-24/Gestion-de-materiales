package interfaces;

import Entidades.Devolucion;

import java.util.List;

public interface IDevolucionDAO {

    boolean agregar(Devolucion devolucion);

    Devolucion consultar(int idMaterial);

    List<Devolucion> consultarTodas();
}