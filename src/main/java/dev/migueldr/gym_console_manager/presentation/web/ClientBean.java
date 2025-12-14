package dev.migueldr.gym_console_manager.presentation.web;

import dev.migueldr.gym_console_manager.model.Client;
import dev.migueldr.gym_console_manager.service.IClientService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;
import jakarta.faces.view.ViewScoped;

import java.io.Serializable;
import java.util.List;

/**
 * Bean JSF de presentación para gestionar clientes desde la interfaz web.
 */
@Named("clientBean")
@ViewScoped
@RequiredArgsConstructor
public class ClientBean implements Serializable {

    private final IClientService clientService;

    @Getter
    private List<Client> clients;
    @Getter
    @Setter
    private boolean creating = true;
    @Getter
    @Setter
    private Client currentClient;
    @Getter
    @Setter
    private Client selectedClient;


    /**
     * Carga inicial de la lista de clientes al abrir la vista.
     */
    @PostConstruct
    public void init() {
        loadClients();
    }

    /**
     * Obtiene todos los clientes de la capa de servicio.
     */
    public void loadClients() {
        this.clients = clientService.listAllClients();
    }

    // Llamado cuando pulsas "Nuevo cliente"
    public void prepareNew() {
        this.currentClient = new Client();
        this.creating = true;
    }

    // Llamado en el botón editar (ya se setea currentClient con f:setPropertyActionListener)
    public void prepareEdit(Integer id) {
        clientService.getClientById(id).ifPresent(c -> this.currentClient = c);
        this.creating = false;
    }

    // Guardar (crear o actualizar)
    public void save() {
        clientService.saveClient(currentClient);
        loadClients();
    }

    /**
     * Elimina un cliente por su identificador.
     */
    public void delete(Integer id) {
        clientService.deleteClient(id);
        loadClients();
    }
}
