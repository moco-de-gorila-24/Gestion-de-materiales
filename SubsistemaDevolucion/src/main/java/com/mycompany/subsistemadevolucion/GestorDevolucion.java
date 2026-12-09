package com.mycompany.subsistemadevolucion;

import dtos.MaterialDTO;
import interfaces.IDevolucionBO;
import interfaces.IMermasBO;

public class GestorDevolucion {
    private IMermasBO mermasBO;
    private IDevolucionBO devolucionBO;

    public GestorDevolucion(){
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public boolean validarMotivoYCondicion(String motivo, String condiciones){
        return  false;
    }

    public boolean consultarDevolucion(int num){
        return false;
    }

    public boolean devolverInventario(MaterialDTO materialDTO){
        return false;
    }

    public boolean agregarMaterialMerma(MaterialDTO materialDTO){
        return false;
    }
}
