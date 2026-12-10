package interfaces;

import Entidades.Mermas;

import java.util.List;

public interface IMermasDAO {

    boolean agregar(Mermas merma);

    List<Mermas> consultarTodas();
}

