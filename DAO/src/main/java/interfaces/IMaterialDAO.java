/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Material;
import excepciones.PersistenciaException;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IMaterialDAO {
    Material consultarMaterial(String nombre) throws PersistenciaException;
    List<Material> consultarMateriales(String nombre) throws PersistenciaException;
    List<Material> consultarMateriales() throws PersistenciaException;
    Material consultarMaterialPorId(int idMaterial) throws PersistenciaException;
    void restarCantidad(Material material, int cantidad) throws PersistenciaException;
    void sumarCantidad(Material material, int cantidad);
}
