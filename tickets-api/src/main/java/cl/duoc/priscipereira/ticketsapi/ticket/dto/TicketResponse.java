package cl.duoc.priscipereira.ticketsapi.ticket.dto;

import cl.duoc.priscipereira.ticketsapi.ticket.model.TicketPriority;
import cl.duoc.priscipereira.ticketsapi.ticket.model.TicketStatus;
import lombok.Builder; // Usaremos Builder para construir la respuesta fácilmente
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class TicketResponse {
    private Long id; // Incluye ID
    private String title;
    private String description;
    private TicketStatus status;
    private TicketPriority priority;
    private String category;
    private LocalDateTime createdAt; // Incluye fecha de creación
    private LocalDateTime updatedAt; // Incluye fecha de actualización
    private String createdBy;
}