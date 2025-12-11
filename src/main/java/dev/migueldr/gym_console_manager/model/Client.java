package dev.migueldr.gym_console_manager.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Indica que esta clase es una entidad JPA
@Data // Lombok genera getters, setters, toString, equals, hashCode, etc.
@NoArgsConstructor // Lombok genera un constructor sin argumentos
@AllArgsConstructor // Lombok genera un constructor con todos los argumentos

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Identity se usa para incremental primary keys y es compatible con todas las bases de datos.

    // * Atributos de la clase Client.
    private Integer id; // Identificador único del cliente
    private String nombre; // String es inmutable y maneja bien los textos
    private String apellido; //
    private String membresia;
}
