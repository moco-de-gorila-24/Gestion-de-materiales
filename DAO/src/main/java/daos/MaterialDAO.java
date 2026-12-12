/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Material;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IMaterialDAO;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cinca
 */
public class MaterialDAO implements IMaterialDAO {
        
    private static MaterialDAO instance;
    
    private MaterialDAO() {
        
    }
    
    public static MaterialDAO getInstance() {
        if(instance == null) {
            instance = new MaterialDAO();
        }
        return instance;
    }

    @Override
    public Material consultarMaterial(String nombre) throws PersistenciaException {
        Material materialConsultado = Almacen.buscarMaterial(nombre);

        if(materialConsultado == null) {
           throw new PersistenciaException("No se encontro el material consultado");
        }
        
        return materialConsultado;       
    }

    @Override
    public List<Material> consultarMateriales(String nombre) throws PersistenciaException {
        List<Material> materiales = Almacen.buscarMateriales(nombre);

        return materiales;
    }

    @Override
    public List<Material> consultarMateriales() throws PersistenciaException {
        List<Material> materiales = Almacen.obtenerMateriales();

        if(materiales == null) {
           throw new PersistenciaException("No se encontraron los materiales");
        }
        
        return materiales;
    }

    @Override
    public void restarCantidad(Material material, int cantidad) throws PersistenciaException {
        Material materialConsultado = Almacen.buscarMaterialPorId(material.getIdMaterial());
        
        if(cantidad <= 0 || cantidad > materialConsultado.getCantidadDisponible()) {
           throw new PersistenciaException("No se puede hacer la operacion porque no hay existencias suficientes.");     
        }       
        materialConsultado.setCantidadDisponible(materialConsultado.getCantidadDisponible() - cantidad);        
    }

    @Override
    public void sumarCantidad(Material material, int cantidad) {
        Material materialConsultado = Almacen.buscarMaterialPorId(material.getIdMaterial());

        if(cantidad <= 0) {
            throw new PersistenciaException("cantidad invalida.");
        }
        materialConsultado.setCantidadDisponible(materialConsultado.getCantidadDisponible() + cantidad);
    }

    @Override
    public Material consultarMaterialPorId(int idMaterial) throws PersistenciaException {
        Material materialConsultado = Almacen.buscarMaterialPorId(idMaterial);

        if(materialConsultado == null) {
           throw new PersistenciaException("No se encontro el material consultado");
        }
        
        return materialConsultado;  
    }


}
