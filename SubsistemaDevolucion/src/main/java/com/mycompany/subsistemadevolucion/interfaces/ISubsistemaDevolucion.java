package com.mycompany.subsistemadevolucion.interfaces;

import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import excepciones.NegocioException;
import java.util.List;

public interface ISubsistemaDevolucion {

    public boolean devolverMaterial(PedidoDTO pedido, MaterialDTO materialDTO, String motivo, String condicion, int cantidad) throws NegocioException;

    public PedidoDTO buscarPedido(int num) throws NegocioException;

    public List<DetallePedidoDTO> cargarMateriales(PedidoDTO pedidoDTO) throws NegocioException;

}
