package com.mycompany.subsistemadevolucion;

import com.mycompany.subsistemadevolucion.interfaces.ISubsistemaDevolucion;
import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;

import java.util.List;

public class SubsistemaDevolucionFachada implements ISubsistemaDevolucion {
    @Override
    public boolean devolverMaterial(MaterialDTO materialDTO) {
        return false;
    }

    @Override
    public PedidoDTO buscarPedido(int num) {
        return null;
    }

    @Override
    public boolean capturarMotivoYCondiciones(String motivo, String condiciones) {
        return false;
    }

    @Override
    public List<DetallePedidoDTO> cargarMateriales(PedidoDTO pedidoDTO) {
        return List.of();
    }
}
