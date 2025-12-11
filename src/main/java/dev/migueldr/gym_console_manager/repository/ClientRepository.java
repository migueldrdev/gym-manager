package dev.migueldr.gym_console_manager.repository;

import dev.migueldr.gym_console_manager.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Interfaz que extiende JpaRepository para operaciones CRUD en la entidad Client
// JpaRepository<T, ID> donde T es la entidad y ID es el tipo de dato del identificador
@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
}
