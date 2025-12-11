package dev.migueldr.gym_console_manager.service;

import dev.migueldr.gym_console_manager.model.Client;
import dev.migueldr.gym_console_manager.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ClientService implements IClientService{

    private final ClientRepository clientRepository;

    @Override
    public List<Client> listAllClients() {
        // Devolver la lista de todos los clientes
        return clientRepository.findAll();
    }

    @Override
    public Optional<Client> getClientById(Integer id) {
        // Buscar el cliente por ID y devolverlo envuelto en un Optional
        return clientRepository.findById(id);
    }

    @Override
    public Client saveClient(Client client) {
        // Guardar el cliente en la base de datos y devolver el cliente guardado
        return clientRepository.save(client);
    }

    @Override
    public boolean deleteClient(Integer id) {
        // Eliminar el cliente por ID
        if (!clientRepository.existsById(id)){
            return false;
        }
        clientRepository.deleteById(id);
        return true;
    }
}
