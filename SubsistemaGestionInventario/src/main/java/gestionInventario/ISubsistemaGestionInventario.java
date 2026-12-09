/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gestionInventario;


import dtos.MaterialDTO;
import dtos.PaqueteDTO;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface ISubsistemaGestionInventario {

    List<MaterialDTO> consultarMaterial();
    List<MaterialDTO> consultarMaterial(String nombre);
    boolean actualizarCantidad(MaterialDTO material, int cantidad);
    boolean validarMaterialDisponible(MaterialDTO material, int cantidad);
    
    boolean agregarMaterial(MaterialDTO material);
    List<PaqueteDTO> consultarPaquetes();
//    List<DetalleReposicionDTO> consultarTodosLosMateriales();
//    SolicitudReposicionDTO generarSolicitudReposicion();
//    SolicitudReposicionDTO generarSolicitudReposicion(List<DetalleReposicionDTO> detalles);
//    List<SolicitudReposicionDTO> consultarSolicitudesReposicion();
       
}
