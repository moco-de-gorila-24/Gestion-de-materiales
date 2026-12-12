/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Pedido;
import adapters.PedidoAdaptador;
import daos.PedidoDAO;
import dtos.PedidoDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IPedidoBO;

/**
 * Objeto negocio que usa AlmacenTemporal temporalmente.
 * @author cinca
 */
public class PedidoBO implements IPedidoBO {
    private static PedidoBO instancia;
    private PedidoDAO pedidoDAO = PedidoDAO.getInstance();
    
    private PedidoBO() {
        
    }
    
    public static PedidoBO getInstance() {
        if(instancia == null) {
            instancia = new PedidoBO();
        }
        return instancia;
    }
       
    @Override
    public PedidoDTO guardarPedido(PedidoDTO pedido) throws NegocioException {
        try {
            Pedido almacenado = pedidoDAO.guardarPedido(PedidoAdaptador.covertirAEntidad(pedido));
            return PedidoAdaptador.convertirADTO(almacenado);
            
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

    @Override
    public PedidoDTO buscarPedido(int idPedido) throws NegocioException {
        try{
            Pedido pedido = pedidoDAO.buscarPedido(idPedido);
            return PedidoAdaptador.convertirADTO(pedido);
        }
        catch (PersistenciaException e){
            throw new NegocioException(e.getMessage());
        }
    }

    @Override
    public boolean restarCantidadMaterial(PedidoDTO pedido, int idMaterial, int cantidad) {
        try{
            Pedido pedidoEntity = PedidoAdaptador.covertirAEntidad(pedido);
            return pedidoDAO.restarCantidad(pedidoEntity, idMaterial, cantidad);
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

}
