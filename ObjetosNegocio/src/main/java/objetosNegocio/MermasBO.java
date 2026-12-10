package objetosNegocio;

import dtos.MaterialDTO;
import interfaces.IMermasBO;

public class MermasBO implements IMermasBO {
    private static MermasBO instancia;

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
        return false;
    }


}
