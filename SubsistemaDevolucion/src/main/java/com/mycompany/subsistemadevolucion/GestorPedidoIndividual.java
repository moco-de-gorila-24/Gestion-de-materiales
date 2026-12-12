package com.mycompany.subsistemadevolucion;

import excepciones.NegocioException;
import excepciones.PersistenciaException;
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

import java.util.List;

public class GestorPedidoIndividual {
    IPedidoBO pedidoBO;
    IMaterialBO materialBO;

    public GestorPedidoIndividual(){
        pedidoBO =  PedidoBO.getInstance();
        materialBO = MaterialBO.getInstance();
    }

    public PedidoDTO buscarPedido(int idPedido) throws NegocioException {
        if(idPedido <= 0){
            throw new NegocioException("El numero de pedido debe ser mayor a 0.");
        }

        PedidoDTO pedido;
        try {
            pedido = pedidoBO.buscarPedido(idPedido);
        } catch (PersistenciaException e) {
            throw new NegocioException("No se pudo consultar el pedido: " + e.getMessage());
        }

        if(pedido == null){
            throw new NegocioException("El pedido " + idPedido + " no fue encontrado.");
        }

        if(pedido.getFecha() == null){
            throw new NegocioException("El pedido " + idPedido + " no tiene fecha de compra registrada.");
        }

        LocalDate compra = pedido.getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate hoy = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(compra, hoy);

        if(dias > 15){
            throw new NegocioException("El pedido " + idPedido + " tiene " + dias
                    + " dias de antiguedad; solo se aceptan devoluciones dentro de 15 dias.");
        }

        if(pedido.getEstado() != null && pedido.getEstado().trim().equalsIgnoreCase("devuelto")){
            throw new NegocioException("El pedido " + idPedido + " ya fue devuelto.");
        }

        return pedido;
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public List<DetallePedidoDTO> cargarMateriale(PedidoDTO pedido) throws NegocioException {
        if(pedido == null){
            throw new NegocioException("No hay un pedido seleccionado.");
        }
        if(pedido.getDetalles() == null || pedido.getDetalles().isEmpty()){
            throw new NegocioException("El pedido " + pedido.getIdPedido() + " no tiene materiales.");
        }
        return pedido.getDetalles();
    }

    public boolean cambiarEstadoPedido(){
        return false;
    }
}
