package com.company.inventory.controller;

import com.company.inventory.dao.IUsuariosDao;
import com.company.inventory.model.Usuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private IUsuariosDao usuariosDao;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // 1. Buscamos al usuario en la base de datos real usando IUsuariosDao
        Optional<Usuarios> usuarioOpt = usuariosDao.findByUsername(username);

        // 2. Validamos si el usuario existe
        if (usuarioOpt.isPresent()) {
            Usuarios usuarioDB = usuarioOpt.get();
            
            // 3. Comparamos la contraseña de la base de datos con la que escribió el usuario
            if (usuarioDB.getPassword().equals(password)) {
                Map<String, Object> response = new HashMap<>();
                response.put("token", "token-generado-exitosamente");
                response.put("username", usuarioDB.getUsername());
                return ResponseEntity.ok(response);
            }
        }

        return ResponseEntity.status(401).body("Credenciales incorrectas");
    }
}