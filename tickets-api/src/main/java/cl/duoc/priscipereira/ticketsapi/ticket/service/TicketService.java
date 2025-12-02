package cl.duoc.priscipereira.ticketsapi.ticket.service;

import cl.duoc.priscipereira.ticketsapi.ticket.dto.*;
import cl.duoc.priscipereira.ticketsapi.ticket.model.Ticket;
import cl.duoc.priscipereira.ticketsapi.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor; // Para inyección de dependencia
import org.springframework.stereotype.Service; // Marca esta clase como un servicio
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException; // Para manejar tickets no encontrados

@Service // Indica a Spring que esta clase contiene la lógica de negocio
@RequiredArgsConstructor // Crea un constructor con todos los campos 'final' para inyectar dependencias
public class TicketService {

    private final TicketRepository ticketRepository; // Repositorio inyectado

    // 1. CREATE (Crear)
    public TicketResponse createTicket(TicketCreateRequest request) {
        // Mapeo del DTO Request a la Entidad (Ticket)
        Ticket ticket = Ticket.builder()
                .title(request.getTitle()).description(request.getDescription())
                .status(request.getStatus()).priority(request.getPriority())
                .category(request.getCategory()).createdBy(request.getCreatedBy())
                .createdAt(LocalDateTime.now()) // LÓGICA: Establecer la fecha de creación actual [cite: 684]
                .deleted(false)
                .build();

        // Guarda en la base de datos y mapea el resultado de vuelta a un DTO Response
        return mapToResponse(ticketRepository.save(ticket));
    }

    // 2. READ (ONE - Leer por ID)
    public TicketResponse getTicketById(Long id) {
        // Busca el ticket por ID. Si no lo encuentra, lanza una excepción [cite: 689-691].
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));
        return mapToResponse(ticket);
    }

    // 3. READ (ALL - Listar todos)
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll().stream()
                .filter(t -> !t.isDeleted()) // LÓGICA: Filtrar por borrado lógico [cite: 695]
                .map(this::mapToResponse) // Convertir cada Entidad a DTO
                .toList();
    }

    // 4. UPDATE (Actualizar)
    public TicketResponse updateTicket(Long id, TicketUpdateRequest request) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));

        // Actualiza los campos desde el Request [cite: 703-707]
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setStatus(request.getStatus());
        ticket.setPriority(request.getPriority());
        ticket.setCategory(request.getCategory());
        ticket.setUpdatedAt(LocalDateTime.now()); // LÓGICA: Establecer la fecha de actualización [cite: 708]

        return mapToResponse(ticketRepository.save(ticket));
    }

    // 5. DELETE (Borrado Lógico)
    public void deleteTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));

        ticket.setDeleted(true); // LÓGICA: Marcar como eliminado [cite: 716]
        ticket.setUpdatedAt(LocalDateTime.now());
        ticketRepository.save(ticket);
    }

    // *** Método Auxiliar (Mapper) ***
    private TicketResponse mapToResponse(Ticket ticket) {
        // Convierte la Entidad Ticket a TicketResponse (DTO) [cite: 720-730]
        return TicketResponse.builder()
                .id(ticket.getId()).title(ticket.getTitle()).description(ticket.getDescription())
                .status(ticket.getStatus()).priority(ticket.getPriority()).category(ticket.getCategory())
                .createdAt(ticket.getCreatedAt()).updatedAt(ticket.getUpdatedAt())
                .createdBy(ticket.getCreatedBy())
                .build();
    }
}