package cl.duoc.priscipereira.ticketsapi.ticket.controller;

import cl.duoc.priscipereira.ticketsapi.ticket.dto.*;
import cl.duoc.priscipereira.ticketsapi.ticket.service.TicketService;
import jakarta.validation.Valid; // Para validar los DTOs
import lombok.RequiredArgsConstructor;
import org.springframework.http.*; // Para tipos de respuesta (ResponseEntity)
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Indica que los métodos devuelven datos REST (JSON/XML) [cite: 743]
@RequestMapping("/api/tickets") // Define la URL base para todos los métodos [cite: 744]
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService; // Servicio inyectado

    // 1. CREATE: POST /api/tickets
    @PostMapping // Mapea la solicitud POST [cite: 748]
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody TicketCreateRequest request) {
        // Retorna el objeto creado con código 201 Created [cite: 751]
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.createTicket(request));
    }

    // 2. READ (ONE): GET /api/tickets/{id}
    @GetMapping("/{id}") // Mapea la solicitud GET con un ID variable [cite: 753]
    public ResponseEntity<TicketResponse> getTicketById(@PathVariable Long id) {
        // Retorna el objeto encontrado con código 200 OK [cite: 756]
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }

    // 3. READ (ALL): GET /api/tickets
    @GetMapping // Mapea la solicitud GET (listado) [cite: 758]
    public ResponseEntity<List<TicketResponse>> getAllTickets() {
        // Retorna la lista con código 200 OK [cite: 759]
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    // 4. UPDATE: PUT /api/tickets/{id}
    @PutMapping("/{id}") // Mapea la solicitud PUT [cite: 761]
    public ResponseEntity<TicketResponse> updateTicket(
            @PathVariable Long id,
            @Valid @RequestBody TicketUpdateRequest request) {
        // Retorna el objeto actualizado con código 200 OK [cite: 765]
        return ResponseEntity.ok(ticketService.updateTicket(id, request));
    }

    // 5. DELETE: DELETE /api/tickets/{id} (Borrado Lógico)
    @DeleteMapping("/{id}") // Mapea la solicitud DELETE [cite: 767]
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        // Retorna código 204 No Content (éxito sin cuerpo de respuesta) [cite: 770]
        return ResponseEntity.noContent().build();
    }
}