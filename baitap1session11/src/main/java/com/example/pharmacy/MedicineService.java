package com.example.pharmacy;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MedicineService {
    private final JdbcTemplate jdbc;

    public MedicineService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Cacheable(value = "medicines", key = "#id")
    public Medicine getById(Long id) {
        String sql = "SELECT id, name, price FROM medicines WHERE id = ?";
        return jdbc.query(sql, (rs, row) -> new Medicine(
                rs.getLong("id"), rs.getString("name"), rs.getBigDecimal("price")), id)
                .stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy thuốc"));
    }
}
