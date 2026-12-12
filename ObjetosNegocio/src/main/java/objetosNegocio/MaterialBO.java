/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Material;
import adapters.MaterialAdaptador;
import daos.MaterialDAO;
import dtos.MaterialDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IMaterialBO;

import java.util.ArrayList;
import java.util.List;

/**
 * Objeto negocio que usa AlmacenTemporal temporalmente.
 * @author cinca
 */
public class MaterialBO implements IMaterialBO {
    
    private static MaterialBO instancia;
    private MaterialDAO materialDAO = MaterialDAO.getInstance();
    
    private MaterialBO() {
        
    }
    
    public static MaterialBO getInstance() {
        if(instancia == null) {
            instancia = new MaterialBO();
        }
        return instancia;
    }
    
    @Override
    public boolean restarCantidad(MaterialDTO material, int cantidad) {
        try { 
            materialDAO.restarCantidad(MaterialAdaptador.convertirAEntidad(material), cantidad);
            return true;
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    
    }

    @Override
    public boolean sumarCantidad(MaterialDTO materialDTO, int cantidad) {
        try {
            materialDAO.restarCantidad(MaterialAdaptador.convertirAEntidad(materialDTO), cantidad);
            return true;
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

    /**
     * Obtiene un material mediante su nombre.
     * 
     * @return el material que coincida con el nombre buscado.
     */
    @Override
    public List<MaterialDTO> consultarMaterial(String nombre) {
        try {
            List<MaterialDTO> materiales = MaterialAdaptador.listaDTOS(materialDAO.consultarMateriales(nombre));
            return materiales;
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

    /**
     * Obtiene la lista de materiales actualmente almacenados.
     * 
     * @return la lista de materiales almcenados.
     */
    @Override
    public List<MaterialDTO> consultarMateriales() {
        try { 
            return MaterialAdaptador.listaDTOS(materialDAO.consultarMateriales());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

    @Override
    public int obtenerCantidadMaterial(MaterialDTO material) throws NegocioException {
        try {
            return materialDAO.consultarMaterialPorId(material.getIdMaterial()).getCantidadDisponible();
        } catch (PersistenciaException e){
            throw new NegocioException(e.getMessage());
        }
    }

    @Override
    public boolean validarMaterialDisponible(MaterialDTO material, int cantidad) throws NegocioException {
        try {
            Material materialEncontrado = materialDAO.consultarMaterialPorId(material.getIdMaterial());
            return materialEncontrado.getCantidadDisponible()>= cantidad;
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }
    
    
    
}
