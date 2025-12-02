package cl.duoc.priscipereira.ticketsapi.report.repository;

import cl.duoc.priscipereira.ticketsapi.report.dto.TicketStatusCount;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository // Marca como repositorio de datos
@RequiredArgsConstructor // Inyecta JdbcTemplate
public class TicketReportJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<TicketStatusCount> getCountByStatus() {
        // Define la consulta SQL nativa [cite: 155-159]
        String sql = """
            SELECT status, COUNT(*) AS count
            FROM tickets
            WHERE deleted = false
            GROUP BY status
            """;

        // Ejecuta la consulta y mapea cada fila usando una función lambda (rs, rowNum)
        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new TicketStatusCount(
                        rs.getString("status"), // Obtiene el valor del estado
                        rs.getLong("count")    // Obtiene el valor del conteo
                )
        );
    }
}