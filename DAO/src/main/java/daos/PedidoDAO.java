/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Pedido;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IPedidoDAO;

/**
 *
 * @author cinca
 */
public class PedidoDAO implements IPedidoDAO {
    
    private static PedidoDAO instance;
    
    private PedidoDAO() {
        
    }
    
    public static PedidoDAO getInstance() {
        if(instance == null) {
            instance = new PedidoDAO();
        }
        return instance;
    }

    @Override
    public Pedido guardarPedido(Pedido pedido) throws PersistenciaException {
        Pedido almacenado = Almacen.guardarPedido(pedido);
        if(almacenado == null) {
            throw new PersistenciaException("No se pudo guardar el pedido");
        }
        return almacenado;
    }

    @Override
    public Pedido buscarPedido(int idPedido) throws PersistenciaException {
        Pedido pedido = Almacen.buscarPedido(idPedido);
        return pedido;
    }

    @Override
    public boolean restarCantidad(Pedido pedido, int idMaterial, int cantidad) {
        return Almacen.restarCantidadMaterialPedido( pedido, idMaterial, cantidad);
    }

}
