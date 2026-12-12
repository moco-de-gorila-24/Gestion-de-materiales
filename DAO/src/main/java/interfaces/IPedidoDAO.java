/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Pedido;
import excepciones.PersistenciaException;

/**
 *
 * @author cinca
 */
public interface IPedidoDAO {
    Pedido guardarPedido(Pedido pedido)throws PersistenciaException;
    Pedido buscarPedido(int numPedido)throws PersistenciaException;
    boolean restarCantidad(Pedido pedido, int idMaterial, int cantidad);
}
