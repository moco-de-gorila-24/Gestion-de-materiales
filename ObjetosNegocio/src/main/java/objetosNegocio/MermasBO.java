package objetosNegocio;

import Entidades.Material;
import Entidades.Mermas;
import adapters.MaterialAdaptador;
import daos.MermasDAO;
import dtos.MaterialDTO;
import excepciones.PersistenciaException;
import interfaces.IMermasBO;

public class MermasBO implements IMermasBO {
    private static MermasBO instancia;
    MermasDAO mermasDAO;

    private MermasBO(){

    }

    public static MermasBO getInstance(){
        if(instancia == null){
            instancia = new MermasBO();
        }
        return instancia;
    }

    @Override
    public boolean agregarMaterialMermas(MaterialDTO materialDTO) {
        try{
            mermasDAO = new MermasDAO();
            Material material = MaterialAdaptador.convertirAEntidad(materialDTO);
            Mermas merma = new Mermas(material.getIdMaterial(), material);
            mermasDAO.agregar(merma);
        }
        catch(PersistenciaException e){
            throw new PersistenciaException(e.getMessage());
        }
        return false;
    }


}
