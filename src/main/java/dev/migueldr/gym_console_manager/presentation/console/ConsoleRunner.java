package dev.migueldr.gym_console_manager.presentation.console;

import dev.migueldr.gym_console_manager.model.Client;
import dev.migueldr.gym_console_manager.service.IClientService;
import dev.migueldr.gym_console_manager.utils.Io;
import dev.migueldr.gym_console_manager.utils.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
@Component
@Profile("console") // Este runner solo se activará cuando ejecutes con el perfil 'console'
@Lazy(false)
public class ConsoleRunner implements CommandLineRunner {
    private final IClientService clientService;
    private final Io io = new Io(new Scanner(System.in), new Validator());

    @Override
    public void run(String... args) {
        boolean running = true;
        while (running) {
            int option = io.menu("=== GYM CONSOLE ===",
                    "Get Clients",
                    "Add Client",
                    "Update Client",
                    "Search Client",
                    "Delete Client",
                    "Exit");
            switch (option) {
                case 1 -> getClientService();
                case 2 -> saveClient();
                case 3 -> updateClient();
                case 4 -> searchClient();
                case 5 -> deleteClient();
                case 6 -> running = false;
                default -> io.print("Invalid option");
            }
        }
        io.print("Exiting...");
    }

    public void getClientService() {
        List<Client> clients = clientService.listAllClients();
        io.print("\n=== Viewing all clients ===");
        if (clients.isEmpty()) {
            io.print("No clients in the gym.");
            return;
        }
        for (Client c : clients) {
            io.print(c.getClass().getSimpleName() + " -> " + c);
        }
    }

    public void saveClient() {
        Client client = captureClientData(new Client());
        Client saved = clientService.saveClient(client);
        io.print("Cliente guardado con id: " + saved.getId());
    }

    public void updateClient() {
        Integer id = io.getInteger("Enter customer Id:");

        // Buscar el cliente existente
        var clientOptional = clientService.getClientById(id);
        if (clientOptional.isEmpty()) {
            io.print("Cliente con id " + id + " no encontrado.");
            return;
        }

        // Actualizar con los nuevos datos
        Client client = captureClientData(clientOptional.get());
        Client updated = clientService.saveClient(client);
        io.print("Cliente actualizado con el id: " + updated.getId());
    }

    /**
     * Método privado reutilizable que captura los datos del cliente desde la consola.
     * Aplica el principio DRY (Don't Repeat Yourself) evitando duplicación de código.
     * <p>
     * Retorna el objeto Client modificado para hacer explícita la transformación
     * y seguir un estilo más funcional y testable (Command-Query Separation).
     *
     * @param client El objeto Client a poblar con los datos capturados
     * @return El mismo objeto Client con los datos actualizados
     */
    private Client captureClientData(Client client) {
        String name = io.getNotEmptyString("Name:");
        String lastName = io.getNotEmptyString("Last Name: ");
        String membership = io.getNotEmptyString("Membership: ");

        client.setNombre(name);
        client.setApellido(lastName);
        client.setMembresia(membership);

        return client;  // Retorna el objeto modificado
    }

    public void searchClient() {
        Integer id = io.getInteger("Enter customer Id:");
        clientService.getClientById(id).ifPresentOrElse(
                client -> io.print("Client found: " + client),
                () -> io.print("Client with id " + id + " not found.")
        );
    }

    public void deleteClient() {
        Integer id = io.getInteger("Enter customer Id:");
        boolean deleted = clientService.deleteClient(id);
        if (deleted) {
            io.print("Client with id " + id + " delete successful.");
        } else {
            io.print("Client with id " + id + " not found.");
        }
    }
}
