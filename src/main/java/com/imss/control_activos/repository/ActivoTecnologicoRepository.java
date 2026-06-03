package com.imss.control_activos.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.imss.control_activos.model.ActivoTecnologico;


    public interface ActivoTecnologicoRepository extends JpaRepository<ActivoTecnologico, Long>, JpaSpecificationExecutor<ActivoTecnologico>{

    }
