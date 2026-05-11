package com.company.inventory.dao;

import com.company.inventory.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IUsuariosDao extends JpaRepository<Usuarios, Long> {

    // Con solo declarar este método, Spring Boot crea automáticamente 
    // la consulta SQL: SELECT * FROM usuarios WHERE username = ?
    Optional<Usuarios> findByUsername(String username);
    
}
