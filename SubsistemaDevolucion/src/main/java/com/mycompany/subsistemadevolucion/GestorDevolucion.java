package com.mycompany.subsistemadevolucion;

import dtos.MaterialDTO;
import interfaces.IDevolucionBO;
import interfaces.IMaterialBO;
import interfaces.IMermasBO;
import objetosNegocio.DevolucionBO;
import objetosNegocio.MaterialBO;
import objetosNegocio.MermasBO;

public class GestorDevolucion {
    private IMermasBO mermasBO;
    private IDevolucionBO devolucionBO;
    private IMaterialBO materialBO;

    public GestorDevolucion(){
        this.mermasBO = MermasBO.getInstance();
        this.devolucionBO = DevolucionBO.getInstance();
        this.materialBO = MaterialBO.getInstance();
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public boolean validarMotivoYCondicion(MaterialDTO materialDTO, String motivo, String condiciones){
        if(motivo.equalsIgnoreCase("Material dañado") && condiciones.equalsIgnoreCase("sellado") || condiciones.equalsIgnoreCase("intacto")){
            agregarMaterialMerma(materialDTO);
            return false;// se va a mermas
        }
        devolverInventario(materialDTO.getIdMaterial(), motivo, condiciones);
        return true; //se va a inventario
    }

    public boolean consultarDevolucion(int num){
        return false;
    }

    public boolean devolverInventario(int idMaterial, String motivo, String condicion){
        devolucionBO.agregarDevolucion(idMaterial, motivo, condicion);
        return false;
    }

    public boolean agregarMaterialMerma(MaterialDTO materialDTO){
        mermasBO.agregarMaterialMermas(materialDTO);
        return false;
    }
}
