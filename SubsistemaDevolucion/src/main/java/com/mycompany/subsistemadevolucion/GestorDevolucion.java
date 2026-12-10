package com.mycompany.subsistemadevolucion;

import dtos.MaterialDTO;
import interfaces.IDevolucionBO;
import interfaces.IMermasBO;
import objetosNegocio.DevolucionBO;
import objetosNegocio.MermasBO;

public class GestorDevolucion {
    private IMermasBO mermasBO;
    private IDevolucionBO devolucionBO;

    public GestorDevolucion(){
        this.mermasBO = MermasBO.getInstance();
        this.devolucionBO = DevolucionBO.getInstance();
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public boolean validarMotivoYCondicion(String motivo, String condiciones){
        if(motivo.equalsIgnoreCase("Material dañado") && condiciones.equalsIgnoreCase("sellado") || condiciones.equalsIgnoreCase("intacto")){

            return false;// se va a mermas
        }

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
