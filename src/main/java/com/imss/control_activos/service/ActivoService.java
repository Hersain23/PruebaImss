
package com.imss.control_activos.service;

import com.imss.control_activos.dto.ActivoResponseDTO;
import java.util.List;
import java.util.stream.Collectors;
import com.imss.control_activos.model.ActivoTecnologico;
import com.imss.control_activos.model.mapper.ActivoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.imss.control_activos.repository.ActivoTecnologicoRepository;

@Service
public class ActivoService {
    
    @Autowired
    private ActivoTecnologicoRepository activoRepository;
    
    @Autowired 
    private ActivoMapper activoMapper;
    
    public List<ActivoResponseDTO> obtenerTodosLosActivos(){
        
        List<ActivoTecnologico> activos = activoRepository.findAll();
        return activos.stream()
                .map(activoMapper::toDTO)
                .collect(Collectors.toList());
        
    }
    /*
    public ActivoResponseDTO obtenerActivoPorId(Long id) {
        ActivoTecnologico activo = activoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activo no encontrado con ID: " + id));
        
        return activoMapper.toDTO(activo);
    }*/
}
