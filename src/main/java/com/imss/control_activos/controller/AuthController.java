package com.imss.control_activos.controller;

import com.imss.control_activos.dto.LoginRequest;
import com.imss.control_activos.security.JwtService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin 
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        try {
            
            System.out.println("=== GENERADOR DE HASH OFICIAL ===");
            String hashReal = passwordEncoder.encode("password123");
            System.out.println("Este es tu HASH REAL para password123: " + hashReal);
            System.out.println("=================================================");
            
            System.out.println("=== DIAGNÓSTICO DE CREDENCIALES ===");
            System.out.println("1. Buscando usuario en BD: " + request.getUsername());
            
            var userDetails = userDetailsService.loadUserByUsername(request.getUsername());
            
            System.out.println("2. Hash encontrado en la BD: " + userDetails.getPassword());
            System.out.println("3. Contraseña enviada desde Postman: " + request.getPassword());
            
            boolean coinciden = passwordEncoder.matches(request.getPassword(), userDetails.getPassword());
            System.out.println("4. ¿Coinciden según BCrypt?: " + (coinciden ? "SÍ" : "NO"));

            if (!coinciden) {
                System.out.println("Deteniendo ejecución: Las contraseñas no coinciden.");
            }
            
            // 1. Validar credenciales oficialmente
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
            
            // 2. Generar token
            String token = jwtService.generateToken(userDetails);
            return Map.of("token", token);

        } catch (Exception e) {
            System.out.println(" ERROR CRÍTICO EN LOGIN: " + e.getMessage());
            throw e;
        }
    }
}
