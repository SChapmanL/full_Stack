package com.firstCRUD.firstCRUD.Gym;

import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class GymMapper {
    /*De Entidad a DTO*/
    /*Para que sea enviada a API*/
    public GymDTO toDTO(Gym gym) {
        if(gym == null) return null;
        GymDTO dto = new GymDTO();
        dto.setCodigoUnico(gym.getCodigoUnico());
        dto.setNombre(gym.getNombre());
        dto.setDistrito(gym.getDistrito());
        dto.setTarifa_regular_soles(gym.getTarifa_regular_soles());
        dto.setMembresia_premium_soles(gym.getMembresia_premium_soles());
        dto.setCapacidad_maxima(gym.getCapacidad_maxima());
        dto.setHorario(gym.getHorario());
        dto.setServicios(gym.getServicios());
        dto.setTelefono(gym.getTelefono());
        dto.setEmail(gym.getEmail());
        return dto;
    }
    /*Dto a Entidad*/
    /*Para que la API lo envie a la BD*/
    public Gym toEntity(GymDTO dto) {
        if(dto == null) return null;
        /*Construir entidad usando el builder*/
        return new Gym.GymBuilder()
                .codigoUnico(dto.getCodigoUnico())
                .nombre(dto.getNombre())
                .distrito(dto.getDistrito())
                .email(dto.getEmail())
                .tarifa_regular_soles(dto.getTarifa_regular_soles())
                .membresia_premium_soles(dto.getMembresia_premium_soles())
                .capacidad_maxima(dto.getCapacidad_maxima())
                .horario(dto.getHorario())
                .telefono(dto.getTelefono())
                .servicios(dto.getServicios())
                .build();
    }
}
