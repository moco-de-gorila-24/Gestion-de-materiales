package com.mycompany.subsistemadevolucion;

import com.mycompany.subsistemadevolucion.interfaces.ISubsistemaDevolucion;
import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;

import java.util.List;

public class SubsistemaDevolucionFachada implements ISubsistemaDevolucion {
    GestorPedidoIndividual gestorPedido;
    GestorDevolucion gestorDevolucion;

    public SubsistemaDevolucionFachada(){
        gestorPedido = new GestorPedidoIndividual();
        gestorDevolucion = new GestorDevolucion();
    }

    @Override
    public boolean devolverMaterial(MaterialDTO materialDTO, String motivo, String condicion, int cantidad) {
        if(capturarMotivoYCondiciones(motivo, condicion)){
            return gestorDevolucion.devolverInventario(materialDTO.getIdMaterial(), motivo, condicion);
        }
        else {
            return gestorDevolucion.agregarMaterialMerma(materialDTO);
        }
    }

    @Override
    public PedidoDTO buscarPedido(int idPedido) {
        return gestorPedido.buscarPedido(idPedido);
    }

    @Override
    public boolean capturarMotivoYCondiciones(String motivo, String condicion) {
        gestorDevolucion.validarMotivoYCondicion(motivo, condicion);
        return false;
    }

    @Override
    public List<DetallePedidoDTO> cargarMateriales(PedidoDTO pedidoDTO) {
        return gestorPedido.cargarMateriale(pedidoDTO);
    }
}
