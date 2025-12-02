package cl.duoc.priscipereira.ticketsapi.ticket.model;

public enum TicketStatus {
    OPEN,        // El ticket ha sido registrado y está a la espera.
    IN_PROGRESS, // El ticket está siendo atendido por un técnico.
    CLOSED       // El ticket ha sido resuelto y cerrado.
}