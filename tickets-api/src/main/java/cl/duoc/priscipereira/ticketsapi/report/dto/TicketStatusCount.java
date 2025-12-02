package cl.duoc.priscipereira.ticketsapi.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // Genera un constructor con 'status' y 'count'
public class TicketStatusCount {
    private String status;
    private Long count; // El resultado de COUNT(*) en SQL
}