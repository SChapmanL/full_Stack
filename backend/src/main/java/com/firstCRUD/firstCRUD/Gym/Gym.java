package com.firstCRUD.firstCRUD.Gym;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name="gimnasios_lima")
public class Gym {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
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

    public Gym() {}

    public Gym(Integer codigoUnico, String nombre, String distrito, Integer tarifa_regular_soles, Integer membresia_premium_soles, Integer capacidad_maxima, String horario, String servicios, String telefono, String email) {
        this.codigoUnico = codigoUnico;
        this.nombre = nombre;
        this.distrito = distrito;
        this.tarifa_regular_soles = tarifa_regular_soles;
        this.membresia_premium_soles = membresia_premium_soles;
        this.capacidad_maxima = capacidad_maxima;
        this.horario = horario;
        this.servicios = servicios;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCodigoUnico() {
        return codigoUnico;
    }

    public void setCodigoUnico(Integer codigoUnico) {
        this.codigoUnico = codigoUnico;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Integer getTarifa_regular_soles() {
        return tarifa_regular_soles;
    }

    public void setTarifa_regular_soles(Integer tarifa_regular_soles) {
        this.tarifa_regular_soles = tarifa_regular_soles;
    }

    public Integer getMembresia_premium_soles() {
        return membresia_premium_soles;
    }

    public void setMembresia_premium_soles(Integer membresia_premium_soles) {
        this.membresia_premium_soles = membresia_premium_soles;
    }

    public Integer getCapacidad_maxima() {
        return capacidad_maxima;
    }

    public void setCapacidad_maxima(Integer capacidad_maxima) {
        this.capacidad_maxima = capacidad_maxima;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**/
    private Gym(GymBuilder builder) {
        this.codigoUnico = builder.codigoUnico;
        this.nombre = builder.nombre;
        this.distrito = builder.distrito;
        this.tarifa_regular_soles = builder.tarifa_regular_soles;
        this.membresia_premium_soles = builder.membresia_premium_soles;
        this.capacidad_maxima = builder.capacidad_maxima;
        this.horario = builder.horario;
        this.servicios = builder.servicios;
        this.telefono = builder.telefono;
        this.email = builder.email;
    }

    /*Clase estatica Builder*/
    public static class GymBuilder {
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

        /*Metodos que se retornan a ellos mismo*/
        public GymBuilder codigoUnico(Integer codigoUnico) {
            this.codigoUnico = codigoUnico;
            return this;
        }

        public GymBuilder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public GymBuilder distrito(String distrito) {
            this.distrito = distrito;
            return this;
        }

        public GymBuilder tarifa_regular_soles(Integer tarifa_regular_soles) {
            this.tarifa_regular_soles = tarifa_regular_soles;
            return this;
        }

        public GymBuilder membresia_premium_soles(Integer membresia_premium_soles) {
            this.membresia_premium_soles = membresia_premium_soles;
            return this;
        }

        public GymBuilder capacidad_maxima(Integer capacidad_maxima) {
            this.capacidad_maxima = capacidad_maxima;
            return this;
        }

        public GymBuilder horario(String horario) {
            this.horario = horario;
            return this;
        }

        public GymBuilder servicios(String servicios) {
            this.servicios = servicios;
            return this;
        }

        public GymBuilder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public GymBuilder email(String email) {
            this.email = email;
            return this;
        }

        /*El metodo builder*/
        public Gym build() {
            return new Gym(this);
        }
    }

}
