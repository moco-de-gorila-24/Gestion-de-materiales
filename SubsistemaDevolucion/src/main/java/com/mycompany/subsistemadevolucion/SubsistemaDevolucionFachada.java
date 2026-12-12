package com.mycompany.subsistemadevolucion;

import com.mycompany.subsistemadevolucion.interfaces.ISubsistemaDevolucion;
import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;

import excepciones.NegocioException;

import java.util.List;

public class SubsistemaDevolucionFachada implements ISubsistemaDevolucion {
    GestorPedidoIndividual gestorPedido;
    GestorDevolucion gestorDevolucion;

    public SubsistemaDevolucionFachada(){
        gestorPedido = new GestorPedidoIndividual();
        gestorDevolucion = new GestorDevolucion();
    }

    @Override
    public boolean devolverMaterial(PedidoDTO pedidoDTO,MaterialDTO materialDTO, String motivo, String condicion, int cantidad) throws NegocioException {
        return gestorDevolucion.validarMotivoYCondicion(pedidoDTO, materialDTO, motivo, condicion, cantidad);
    }

    @Override
    public PedidoDTO buscarPedido(int idPedido) throws NegocioException {
        return gestorPedido.buscarPedido(idPedido);
    }

    @Override
    public List<DetallePedidoDTO> cargarMateriales(PedidoDTO pedidoDTO) throws NegocioException {
        return gestorPedido.cargarMateriale(pedidoDTO);
    }
}
