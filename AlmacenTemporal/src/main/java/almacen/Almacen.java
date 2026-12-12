/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package almacen;

import Entidades.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class Almacen {
    
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Direccion> direcciones = new ArrayList<>();
    private static List<Pedido> pedidos = new ArrayList<>();
    private static List<Material> materiales = new ArrayList<>();
    private static List<DetallePedido> detallePedido = new ArrayList<>();
    private static List<Mermas> mermas = new ArrayList<>();
    private static List<Devolucion> devoluciones = new ArrayList<>();

    //private static List<SolicitudReposicionDTO> solicitudesReposicion = new ArrayList<>();
    private static int siguienteIdSolicitudReposicion = 1;
    
    private static int siguienteIdPropuesta = 1;

    static {
        clientes.add(new Cliente(1, "Michelle", "Castillo", "Vizcarra", "1234567890"));
        direcciones.add(new Direccion(1, 1, "Mar amarillo", "Prados del Tepeyac", 123, 54678));
        materiales.add(new Material(1, "Block de construccion", "cualquiera", 12f, "pieza", 500, "Block"));
        materiales.add(new Material(2, "Varilla metalica corrugada 3/8", "cualquiera", 20f, "m", 300, "Varilla"));
        materiales.add(new Material(3, "Bulto de cemento 25kg", "Cemex", 50f, "bulto", 9, "Cemento"));
        materiales.add(new Material(4, "Bulto de cemento 25kg", "PANAM", 48f, "bulto", 40, "Cemento"));
        detallePedido.add(new DetallePedido(materiales.getFirst(), 50, materiales.getFirst().getPrecioUnitario(), 600));
        detallePedido.add(new DetallePedido(materiales.get(2), 10, materiales.get(2).getPrecioUnitario(), 500));
        pedidos.add(new Pedido(1, "Domicilio", new Date(), "Entregado", 1200.00f, clientes.getFirst(), detallePedido, direcciones.getFirst()));
    }
    
    public static Cliente obtenerCliente() {
        if (clientes.isEmpty()) {
            return null;
        }

        return clientes.get(0);
    }

    public static Cliente GuardarCliente(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        if (cliente.getIdCliente() <= 0) {
            int siguienteId = 1;

            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).getIdCliente() >= siguienteId) {
                    siguienteId = clientes.get(i).getIdCliente() + 1;
                }
            }

            cliente.setIdCliente(siguienteId);
        }
        
        clientes.add(cliente);
        return cliente;
    }

    public static List<Cliente> obtenerClientes() {
        return clientes;
    }

    public static Cliente buscarCliente(String telefono) {
        if (telefono == null) {
            return null;
        }

        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getTelefono().equals(telefono.trim())) {
                return clientes.get(i);
            }
        }

        return null;
    }
    
    
    public static List<Material> obtenerMateriales() {
        return new ArrayList<>(materiales);
    }

    public static Material buscarMaterial(String nombre){
        if(nombre == null) {
           return null;
        }
        for(Material material: obtenerMateriales()){
            if(material.getNombre() != null && material.getNombre().toLowerCase().contains(nombre.toLowerCase())){
                return material;
            }
        }
        return null;
    }

    public static List<Material> buscarMateriales(String nombre) {
        if (nombre == null) {
            return null;
        }

        List<Material> materiales = new ArrayList<>();
        String filtro = nombre.toLowerCase();

        for (Material material : obtenerMateriales()) {
            if (material.getNombre() != null
                    && material.getNombre().toLowerCase().contains(filtro)) {
                materiales.add(material);
            }
        }
        return materiales;
    }
        
    
    public static Material buscarMaterialPorId(int id){
        if(id < 0) {
           return null;
        }
        for(Material material: obtenerMateriales()){
            if(material.getIdMaterial() == id){
                return material;
            }
        }
        return null;
    }

    public static List<Paquete> obtenerPaquetes() {
        List<DetallePaquete> detallespaquete = new ArrayList<>();
        // o sea que la barda usa 50 blocks de construccion y 10 bultos de cemento
        detallespaquete.add(new DetallePaquete(obtenerMateriales().get(0), 50));
        detallespaquete.add(new DetallePaquete(obtenerMateriales().get(2), 10));
        
        List<Paquete> paquetes = new ArrayList<>();
        paquetes.add(new Paquete(1, "Barda de block 10m", 10, "m", "Barda", detallespaquete));
        return paquetes;
    }
    
    public static PropuestaMateriales obtenerPropuestaMock() {
        
        List<DetallePropuesta> detallesPropuesta = new ArrayList<>();
        
        detallesPropuesta.add(new DetallePropuesta(obtenerMateriales().get(0), 50, 12f));
        detallesPropuesta.add(new DetallePropuesta(obtenerMateriales().get(2), 10, 50f));
        return new PropuestaMateriales(1100f, 60, detallesPropuesta);
    }
    
    public static List<Direccion> obtenerDirecciones(int idCliente) {
        List<Direccion> direccionesCliente = new ArrayList<>();
        
        for(int i = 0; i< direcciones.size(); i++) {
            Direccion direccion = direcciones.get(i);           
            if(direccion.getIdCliente() == idCliente) {
                direccionesCliente.add(direccion);
            }
        }

        return direccionesCliente;
     }
    
    
    public static Direccion guardarDireccion(int idCliente, Direccion direccion) {
        if (idCliente<= 0 || direccion == null) {
            return null;
        }
        direccion.setIdCliente(idCliente);
        direcciones.add(direccion);
        return direccion;
    }
    
    
    public static Pedido guardarPedido(Pedido pedido) {
        if(pedido == null) {           
           return null;
        }
        
        int id = 1;
        for(int i = 0; i<pedidos.size(); i++) {
            if(pedidos.get(i).getIdPedido() >= id) {
                id = pedidos.get(i).getIdPedido() + 1;
            }
        }
        pedido.setIdPedido(id);
        pedidos.add(pedido);
        return pedido;
    }

    public static Pedido buscarPedido(int numPedido){
        if(numPedido < 0){
            return null;
        }

        for (int i = 0; i < pedidos.size(); i++) {
            if(pedidos.get(i).getIdPedido() == numPedido){
                 return pedidos.get(i);
            }
        }
        return null;
    }

    public static boolean agregarAMermas(Mermas merma){
        if(merma == null){
            return false;
        }

        mermas.add(merma);
        return true;
    }

    public static Devolucion agregarDevolucion(Devolucion devolucion ){
        if(devolucion == null){
            return null;
        }
        devoluciones.add(devolucion);
        return null;
    }

    public static boolean restarCantidadMaterialPedido(Pedido pedidoRecibido, int idMaterial, int cantidad){
        Pedido pedido = buscarPedido(pedidoRecibido.getIdPedido());
        if (pedido == null) {
            return false;
        }

        for (int i = 0; i < pedido.getDetalles().size(); i++) {
            if(pedido.getDetalles().get(i).getMaterial().getIdMaterial() == idMaterial){
                int cantiadOriginal = pedido.getDetalles().get(i).getCantidad();

                if (cantidad > cantiadOriginal) {
                    return false;
                }

                int cantidadFinal = cantiadOriginal - cantidad ;

                pedido.getDetalles().get(i).setCantidad(cantidadFinal);

            }
        }

        int materialesDevueltos = 0;
        for (int i = 0; i < pedido.getDetalles().size(); i++) {
            if (pedido.getDetalles().get(i).getCantidad() == 0) {
                materialesDevueltos++;
            }
            if(materialesDevueltos == pedido.getDetalles().size()){
                pedido.setEstado("devuelto");
            }
        }

        return true;
    }
}
    
   // public static boolean guardarSolicitudReposicion(SolicitudReposicionDTO solicitud) {
      //  if (solicitud == null) {
      //      return false;
       // }

       //solicitud.setIdSolicitud(siguienteIdSolicitudReposicion++);
       // solicitud.setFechaSolicitud(new Date());
       // solicitud.setEstado("PENDIENTE");
        //return solicitudesReposicion.add(solicitud);
    //}

    //public static List<SolicitudReposicionDTO> obtenerSolicitudesReposicion() {
        //return new ArrayList<>(solicitudesReposicion);
    //}

