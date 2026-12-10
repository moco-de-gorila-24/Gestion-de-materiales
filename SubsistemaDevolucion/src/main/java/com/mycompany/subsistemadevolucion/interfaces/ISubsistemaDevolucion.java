package com.mycompany.subsistemadevolucion.interfaces;

import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import java.util.List;

public interface ISubsistemaDevolucion {

    public boolean devolverMaterial(MaterialDTO materialDTO, String motivo, String condicion, int cantidad);

    public PedidoDTO buscarPedido(int num);

    public boolean capturarMotivoYCondiciones(String motivo, String condiciones);

    public List<DetallePedidoDTO> cargarMateriales(PedidoDTO pedidoDTO);

}
