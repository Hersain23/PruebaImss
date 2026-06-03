
package com.imss.control_activos.controller;

import com.imss.control_activos.dto.ActivoResponseDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.imss.control_activos.service.ActivoService;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/activos")
public class ActivoController {
    
    @Autowired
    private ActivoService activoService;
    
    @GetMapping
    public ResponseEntity<List<ActivoResponseDTO>> listarTodo(){
       return ResponseEntity.ok(activoService.obtenerTodosLosActivos());
    }
}
