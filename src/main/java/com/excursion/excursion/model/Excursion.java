package com.excursion.excursion.model;

public class Excursion {
    private Long idExcursion;
    private String nombreExcursion;
    private java.sql.Date fechaSalida;
    private java.sql.Date fechaRegreso;
    private String lugarSalida;
    private Long idAutobus;

    public Long getIdExcursion() {
        return idExcursion;
    }
    public void setIdExcursion(Long idExcursion) {
        this.idExcursion = idExcursion;
    }
    public String getNombreExcursion() {
        return nombreExcursion;
    }
    public void setNombreExcursion(String nombreExcursion) {
        this.nombreExcursion = nombreExcursion;
    }
    public java.sql.Date getFechaSalida() {
        return fechaSalida;
    }
    public void setFechaSalida(java.sql.Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public java.sql.Date getFechaRegreso() {
        return fechaRegreso;
    }
    public void setFechaRegreso(java.sql.Date fechaRegreso) {
        this.fechaRegreso = fechaRegreso;
    }
    public String getLugarSalida() {
        return lugarSalida;
    }
    public void setLugarSalida(String lugarSalida) {
        this.lugarSalida = lugarSalida;
    }
    public Long getIdAutobus() {
        return idAutobus;
    }
    public void setIdAutobus(Long idAutobus) {
        this.idAutobus = idAutobus;
    }
}
