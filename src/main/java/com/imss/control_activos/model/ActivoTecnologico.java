package com.imss.control_activos.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.imss.control_activos.model.enums.EstadoActivo;

@Entity
@Table(name = "Activos_Tecnologicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivoTecnologico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idActivo;
	
	@Column(nullable = false, unique = true, length = 20)
	private String folio;
	
	@Column(name = "num_serie", nullable = false, unique = true, length = 50)
	private String numSerie;
	
	@Column(nullable = false, length = 50)
	private String marca;
	
	@Column(nullable = false, length = 50)
	private String modelo;
	
	@Column(name = "costo_adquisicion", nullable = false, precision = 12, scale = 2)
	private BigDecimal costoAdquisicion;
	
	@Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private EstadoActivo estado;
	
	@Column(name = "fecha_ingreso", updatable = false)
	private LocalDateTime fechaIngreso;
	
	@Column(name = "fecha_baja")
	private LocalDateTime fechaBaja;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "FK_id_categoria")
	private Categoria categoria;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "FK_id_responsable")
	private Responsable responsable;
	
	@PrePersist
	protected void onCreate() {
		this.fechaIngreso = LocalDateTime.now();
	}
	
}
