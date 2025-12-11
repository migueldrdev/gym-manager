package dev.migueldr.gym_console_manager.service;

import dev.migueldr.gym_console_manager.model.Client;

import java.util.List;
import java.util.Optional;

public interface IClientService {
    // Obtener la lista de todos los clientes
    List<Client> listAllClients();
    // Obtener un cliente por su ID
    // Devuelve un Optional que puede estar vacío si no se encuentra el cliente
    Optional<Client> getClientById(Integer id);
    /*
        Sirve para crear o actualizar un cliente
        Si el cliente tiene un id existente, se actualiza; si no, se crea uno nuevo
    */
    Client saveClient(Client client);
    // Eliminar un cliente por su ID
    boolean deleteClient(Integer id);
}
