package cl.duoc.priscipereira.ticketsapi.report.controller;

import cl.duoc.priscipereira.ticketsapi.report.dto.TicketStatusCount;
import cl.duoc.priscipereira.ticketsapi.report.repository.TicketReportJdbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports") // Define la URL base /api/reports [cite: 178]
@RequiredArgsConstructor
public class TicketReportController {

    private final TicketReportJdbcRepository repository;

    @GetMapping("/tickets-by-status") // Endpoint completo: GET /api/reports/tickets-by-status [cite: 182]
    public List<TicketStatusCount> getTicketsByStatus() {
        return repository.getCountByStatus(); // Llama al repositorio JDBC [cite: 184]
    }
}