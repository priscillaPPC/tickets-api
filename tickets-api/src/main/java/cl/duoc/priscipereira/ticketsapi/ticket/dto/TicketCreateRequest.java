package cl.duoc.priscipereira.ticketsapi.ticket.dto;

import cl.duoc.priscipereira.ticketsapi.ticket.model.TicketPriority;
import cl.duoc.priscipereira.ticketsapi.ticket.model.TicketStatus;
import jakarta.validation.constraints.NotBlank; // Campo no puede ser nulo ni vacío (String)
import jakarta.validation.constraints.NotNull; // Campo no puede ser nulo
import lombok.Data;

@Data
public class TicketCreateRequest {
    @NotBlank
    private String title;

    private String description; // Opcional, no lleva anotación de validación

    @NotNull
    private TicketStatus status;

    @NotNull
    private TicketPriority priority;

    @NotBlank
    private String category;

    @NotBlank
    private String createdBy; // Quién lo crea
}