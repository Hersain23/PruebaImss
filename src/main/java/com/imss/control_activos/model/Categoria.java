package com.imss.control_activos.model;



import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long IdCategoria;
	
	@Column(nullable = false, length = 100)
	private String nombre;
	
	@Column(name = "codigo_prefijo", nullable = false, unique = true, length = 3)
	private String codigoPrefijo;
	
	@OneToMany(mappedBy = "categoria")
	private List<ActivoTecnologico> activos;
}
