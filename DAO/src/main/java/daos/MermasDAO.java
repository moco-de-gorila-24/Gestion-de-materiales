package daos;

import Entidades.Mermas;
import interfaces.IMermasDAO;

import java.util.List;

public class MermasDAO implements IMermasDAO {
    @Override
    public boolean agregar(Mermas merma) {
        return false;
    }

    @Override
    public List<Mermas> consultarTodas() {
        return List.of();
    }
}
