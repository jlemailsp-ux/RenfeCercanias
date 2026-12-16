package com.ejemplo.renfecercanias.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ejemplo.renfecercanias.model.Tren;

@Repository
public class TrenRepository {

    private final JdbcTemplate jdbcTemplate;

    public TrenRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Tren> obtenerTodos() {
    	
        /* Consulta SELECT: todos los campos
         * horarios se almacenan como VARCHAR en MySQL. */
    	
        String sql = "SELECT hora_salida, origen, hora_llegada, destino "
                   + "FROM trenes ORDER BY id";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Tren(
                rs.getString("hora_salida"),
                rs.getString("origen"),
                rs.getString("hora_llegada"),
                rs.getString("destino")
        ));
    }
}
