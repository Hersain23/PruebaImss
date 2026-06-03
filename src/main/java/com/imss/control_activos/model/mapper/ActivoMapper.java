package com.imss.control_activos.model.mapper;

import org.springframework.stereotype.Component;
import com.imss.control_activos.dto.ActivoResponseDTO;
import com.imss.control_activos.model.ActivoTecnologico;

@Component
public class ActivoMapper {

	public ActivoResponseDTO toDTO(ActivoTecnologico activo) {
		if(activo == null ) return null;
		return ActivoResponseDTO.builder()
                .idActivo(activo.getIdActivo())
                .folio(activo.getFolio())
                .numSerie(activo.getNumSerie())
                .marca(activo.getMarca())
                .modelo(activo.getModelo())
                .estado(activo.getEstado() != null ? activo.getEstado().name() : null)
                .costoAdquisicion(activo.getCostoAdquisicion())
                .fechaIngreso(activo.getFechaIngreso())
                .nombreCategoria(activo.getCategoria() != null ? activo.getCategoria().getNombre() : "Sin categoría")
                .build();
				
	}
}
