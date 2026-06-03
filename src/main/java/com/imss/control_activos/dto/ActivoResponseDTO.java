package com.imss.control_activos.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivoResponseDTO {

	private Long idActivo;
	private String folio;
	private String numSerie;
	private String marca;
	private String modelo;
	private String estado;
	private BigDecimal costoAdquisicion;
	private LocalDateTime fechaIngreso;
	
	private String nombreCategoria; 
	
}

