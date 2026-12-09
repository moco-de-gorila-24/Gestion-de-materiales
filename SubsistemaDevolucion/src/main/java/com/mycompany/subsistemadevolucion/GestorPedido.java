package com.mycompany.subsistemadevolucion;

import dtos.MaterialDTO;
import dtos.PedidoDTO;
import interfaces.IMaterialBO;
import interfaces.IPedidoBO;

import java.util.List;

public class GestorPedido {
    IPedidoBO pedidoBO;
    IMaterialBO materialBO;

    public GestorPedido(){

    }

    public boolean buscarPedido(int numPedido){
        return false;
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public List<MaterialDTO> cargarMateriale(PedidoDTO Pedido){
        return null;
    }

    public boolean cambiarEstadoPedido(){
        return false;
    }
}
