/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import dtos.MaterialDTO;
import excepciones.NegocioException;
import java.util.List;

/**
 * Interfaz/Contrato de MaterialBO.
 * @author cinca
 */
public interface IMaterialBO {
    boolean restarCantidad(MaterialDTO material, int cantidad);
    boolean sumarCantidad(MaterialDTO materialDTO, int cantidad);
    List<MaterialDTO> consultarMaterial(String nombre);
    List<MaterialDTO> consultarMateriales();
    int obtenerCantidadMaterial(MaterialDTO material) throws NegocioException;
    boolean validarMaterialDisponible(MaterialDTO material, int cantidad) throws NegocioException;
}
