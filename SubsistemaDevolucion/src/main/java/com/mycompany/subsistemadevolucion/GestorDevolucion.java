package com.mycompany.subsistemadevolucion;

import dtos.DetallePedidoDTO;
import dtos.MaterialDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import dtos.PedidoDTO;
import interfaces.IDevolucionBO;
import interfaces.IMaterialBO;
import interfaces.IMermasBO;
import interfaces.IPedidoBO;
import objetosNegocio.DevolucionBO;
import objetosNegocio.MaterialBO;
import objetosNegocio.MermasBO;
import objetosNegocio.PedidoBO;

import java.util.Locale;

public class GestorDevolucion {
    private IMermasBO mermasBO;
    private IDevolucionBO devolucionBO;
    private IMaterialBO materialBO;
    private IPedidoBO pedidoBO;

    public GestorDevolucion(){
        this.mermasBO = MermasBO.getInstance();
        this.devolucionBO = DevolucionBO.getInstance();
        this.materialBO = MaterialBO.getInstance();
        this.pedidoBO = PedidoBO.getInstance();
    }

    public MaterialDTO seleccionarMaterial(MaterialDTO materialDTO){
        return null;
    }

    public boolean validarMotivoYCondicion(PedidoDTO pedidoDTO, MaterialDTO materialDTO, String motivo, String condiciones, int cantidad) throws NegocioException {
        validarDatosDevolucion(pedidoDTO, materialDTO, motivo, condiciones, cantidad);

        try {
            if(motivo.equalsIgnoreCase("Material dañado") && (condiciones.equalsIgnoreCase("sellado") || condiciones.equalsIgnoreCase("intacto"))){
                agregarMaterialMerma(materialDTO);
                restarCantidadMaterialPedido(pedidoDTO, materialDTO, cantidad);
                return false;// se va a mermas
            }
            else{
                devolverInventario(materialDTO, motivo, condiciones, cantidad);
                restarCantidadMaterialPedido(pedidoDTO, materialDTO, cantidad);
                return true; //se va a inventario
            }
        } catch (PersistenciaException e) {
            throw new NegocioException("No se pudo completar la devolucion: " + e.getMessage());
        }
    }

    /**
     * Valida los datos de la devolucion antes de modificar inventario, mermas o pedido.
     */
    private void validarDatosDevolucion(PedidoDTO pedidoDTO, MaterialDTO materialDTO, String motivo, String condiciones, int cantidad) throws NegocioException {
        if(pedidoDTO == null){
            throw new NegocioException("No hay un pedido seleccionado.");
        }
        if(materialDTO == null){
            throw new NegocioException("No hay un material seleccionado.");
        }
        if(motivo == null || motivo.isBlank()){
            throw new NegocioException("Debe seleccionar un motivo de devolucion.");
        }
        if(condiciones == null || condiciones.isBlank()){
            throw new NegocioException("Debe indicar la condicion del material.");
        }
        if(cantidad <= 0){
            throw new NegocioException("La cantidad a devolver debe ser mayor a 0.");
        }

        DetallePedidoDTO detalle = buscarDetalle(pedidoDTO, materialDTO.getIdMaterial());
        if(detalle == null){
            throw new NegocioException("El material " + materialDTO.getNombre()
                    + " no pertenece al pedido " + pedidoDTO.getIdPedido() + ".");
        }
        if(cantidad > detalle.getCantidad()){
            throw new NegocioException("No se pueden devolver " + cantidad + " unidades de "
                    + materialDTO.getNombre() + "; en el pedido solo hay " + detalle.getCantidad() + ".");
        }
    }

    private DetallePedidoDTO buscarDetalle(PedidoDTO pedidoDTO, int idMaterial){
        if(pedidoDTO.getDetalles() == null){
            return null;
        }
        for(DetallePedidoDTO detalle : pedidoDTO.getDetalles()){
            if(detalle.getMaterial() != null && detalle.getMaterial().getIdMaterial() == idMaterial){
                return detalle;
            }
        }
        return null;
    }

    public boolean consultarDevolucion(int num){
        return false;
    }

    public boolean devolverInventario(MaterialDTO materialDTO, String motivo, String condicion, int cantidad){
        materialBO.sumarCantidad(materialDTO, cantidad);
        devolucionBO.agregarDevolucion(materialDTO.getIdMaterial(), motivo, condicion);
        return false;
    }

    public boolean agregarMaterialMerma(MaterialDTO materialDTO){
        mermasBO.agregarMaterialMermas(materialDTO);
        return false;
    }

    public void restarCantidadMaterialPedido(PedidoDTO pedidoDTO,MaterialDTO materialDTO, int cantidad) throws NegocioException {
        if(!pedidoBO.restarCantidadMaterial(pedidoDTO, materialDTO.getIdMaterial(), cantidad)){
            throw new NegocioException("No se pudo descontar la cantidad devuelta del pedido " + pedidoDTO.getIdPedido() + ".");
        }
    }
}
