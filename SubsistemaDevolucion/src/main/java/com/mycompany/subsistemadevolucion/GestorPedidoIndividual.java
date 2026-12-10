package com.mycompany.subsistemadevolucion;

import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import interfaces.IMaterialBO;
import interfaces.IPedidoBO;
import objetosNegocio.MaterialBO;
import objetosNegocio.PedidoBO;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

public class GestorPedidoIndividual {
    IPedidoBO pedidoBO;
    IMaterialBO materialBO;

    public GestorPedidoIndividual(){
        pedidoBO =  PedidoBO.getInstance();
        materialBO = MaterialBO.getInstance();
    }

    public PedidoDTO buscarPedido(int idPedido){
        if(idPedido < 0){
            return null;
        }

        PedidoDTO pedido = pedidoBO.buscarPedido(idPedido);

        if(pedido == null){
            return null;
        }

        LocalDate compra = pedido.getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate hoy = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(compra, hoy);

        if(dias > 15){
            return null;
        }

        if(pedido.getEstado().trim().equalsIgnoreCase("devuelto")){
            return null;
        }

        return pedido;
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public List<DetallePedidoDTO> cargarMateriale(PedidoDTO pedido){

        return pedido.getDetalles();
    }

    public boolean cambiarEstadoPedido(){
        return false;
    }
}
