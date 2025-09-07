package com.excursion.excursion.repository;

import com.excursion.excursion.model.Excursion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ExcursionRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Excursion> findAll() {
        return jdbc.query("SELECT * FROM TBL_EXCURSION", (rs, rowNum) -> {
            Excursion e = new Excursion();
            e.setIdExcursion(rs.getLong("ID_EXCURSION"));
            e.setNombreExcursion(rs.getString("NOMBRE_EXCURSION"));
            e.setFechaSalida(rs.getDate("FECHA_SALIDA"));
            e.setFechaRegreso(rs.getDate("FECHA_REGRESO"));
            e.setLugarSalida(rs.getString("LUGAR_SALIDA"));
            e.setIdAutobus(rs.getLong("ID_AUTOBUS"));
            return e;
        });
    }

    public Excursion findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_EXCURSION WHERE ID_EXCURSION = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Excursion e = new Excursion();
                e.setIdExcursion(rs.getLong("ID_EXCURSION"));
                e.setNombreExcursion(rs.getString("NOMBRE_EXCURSION"));
                e.setFechaSalida(rs.getDate("FECHA_SALIDA"));
                e.setFechaRegreso(rs.getDate("FECHA_REGRESO"));
                e.setLugarSalida(rs.getString("LUGAR_SALIDA"));
                e.setIdAutobus(rs.getLong("ID_AUTOBUS"));
                return e;
            });
    }

    public void save(Excursion e) {
        jdbc.update("INSERT INTO TBL_EXCURSION (NOMBRE_EXCURSION, FECHA_SALIDA, FECHA_REGRESO, LUGAR_SALIDA, ID_AUTOBUS) VALUES (?, ?, ?, ?, ?)",
            e.getNombreExcursion(), e.getFechaSalida(), e.getFechaRegreso(), e.getLugarSalida(), e.getIdAutobus());
    }

    public void update(Excursion e) {
        jdbc.update("UPDATE TBL_EXCURSION SET NOMBRE_EXCURSION = ?, FECHA_SALIDA = ?, FECHA_REGRESO = ?, LUGAR_SALIDA = ?, ID_AUTOBUS = ? WHERE ID_EXCURSION = ?",
            e.getNombreExcursion(), e.getFechaSalida(), e.getFechaRegreso(), e.getLugarSalida(), e.getIdAutobus(), e.getIdExcursion());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_EXCURSION WHERE ID_EXCURSION = ?", id);
    }
}