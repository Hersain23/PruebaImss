package com.imss.control_activos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Responsables")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Responsable {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idResponsable;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String area;
}
