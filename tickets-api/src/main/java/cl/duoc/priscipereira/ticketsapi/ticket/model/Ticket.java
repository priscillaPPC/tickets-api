package cl.duoc.priscipereira.ticketsapi.ticket.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity // 1. Indica que esta clase es una entidad JPA y se mapea a una tabla.
@Table(name = "tickets") // 2. Especifica el nombre de la tabla en la base de datos.
@Getter @Setter // 3. Anotaciones de Lombok: Genera getters y setters automáticamente.
@NoArgsConstructor @AllArgsConstructor // 4. Anotaciones de Lombok: Genera constructores.
@Builder // 5. Anotación de Lombok: Permite usar el patrón Builder (Ticket.builder()...).
public class Ticket {

    // Campo ID (Clave Primaria)
    @Id // 6. Marca el campo como la clave primaria.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 7. Configura la generación automática del ID.
    private Long id;

    // Campos de datos
    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    // Mapeo del Enum TicketStatus
    @Enumerated(EnumType.STRING) // 8. Almacena el Enum como texto (OPEN, IN_PROGRESS, CLOSED).
    @Column(nullable = false)
    private TicketStatus status;

    // Mapeo del Enum TicketPriority
    @Enumerated(EnumType.STRING) // 9. Almacena el Enum como texto (LOW, MEDIUM, HIGH).
    @Column(nullable = false)
    private TicketPriority priority;

    @Column(nullable = false)
    private String category;

    // Campos de Auditoría y Control
    @Column(nullable = false)
    private LocalDateTime createdAt; // Fecha de creación

    private LocalDateTime updatedAt; // Fecha de última modificación

    @Column(nullable = false)
    private String createdBy; // Usuario que creó el ticket

    @Column(nullable = false)
    private boolean deleted = false; // 10. Campo para el Borrado Lógico
}