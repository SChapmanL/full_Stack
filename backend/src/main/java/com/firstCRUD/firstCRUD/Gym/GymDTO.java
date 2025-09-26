package com.firstCRUD.firstCRUD.Gym;

public class GymDTO {
    private Integer codigoUnico;
    private String nombre;
    private String distrito;
    private Integer tarifa_regular_soles;
    private Integer membresia_premium_soles;
    private Integer capacidad_maxima;
    private String horario;
    private String servicios;
    private String telefono;
    private String email;

    /*todos los atributos que el json tmb leera y enviara*/
    public GymDTO() {}

    public Integer getCodigoUnico() {
        return codigoUnico;
    }

    public void setCodigoUnico(Integer codigoUnico) {
        this.codigoUnico = codigoUnico;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public Integer getCapacidad_maxima() {
        return capacidad_maxima;
    }

    public void setCapacidad_maxima(Integer capacidad_maxima) {
        this.capacidad_maxima = capacidad_maxima;
    }

    public Integer getMembresia_premium_soles() {
        return membresia_premium_soles;
    }

    public void setMembresia_premium_soles(Integer membresia_premium_soles) {
        this.membresia_premium_soles = membresia_premium_soles;
    }

    public Integer getTarifa_regular_soles() {
        return tarifa_regular_soles;
    }

    public void setTarifa_regular_soles(Integer tarifa_regular_soles) {
        this.tarifa_regular_soles = tarifa_regular_soles;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }
}
