package com.firstCRUD.firstCRUD.Gym;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class GymService {
    private final GymRepository gymRepository;
    private final GymMapper gymMapper;

    @Autowired
    /*CONSTRUCTOR*/
    public GymService(GymRepository gymRepository,  GymMapper gymMapper) {
        this.gymRepository = gymRepository;
        this.gymMapper = new GymMapper();
    }

    public List<GymDTO> getGyms() {
        return gymRepository.findAll().stream().map(gymMapper::toDTO).collect(Collectors.toList());
    }

    public List<GymDTO> getGymsByCodigo(Integer codigo) {
        return gymRepository.findByCodigoUnico(codigo).stream().map(gymMapper::toDTO).collect(Collectors.toList());
    }

    public List<GymDTO> getGymsByName(String name) {
        return gymRepository.findByNombre(name).stream().map(gymMapper::toDTO).collect(Collectors.toList());
    }

    public List<GymDTO> getGymsByDistrict(String district) {
        return gymRepository.findByDistrito(district).stream().map(gymMapper::toDTO).collect(Collectors.toList());
    }

    public List<GymDTO> getGymsByEmail(String email) {
        return gymRepository.findByEmail(email).stream().map(gymMapper::toDTO).collect(Collectors.toList());
    }

    /*Operaciones de INSERT*/
    public GymDTO addGym(GymDTO dto) {
        Gym gymSaved = gymMapper.toEntity(dto);
        gymSaved.setCodigoUnico(null);
        Gym gymAnadido = gymRepository.save(gymSaved);
        return gymMapper.toDTO(gymAnadido);
    }

    /*Operaciones de UPDATE*/

    public GymDTO updateGym(GymDTO gymDTO) {
        /*Manejo si el gym no existe*/
        Optional<Gym> currentGym = gymRepository.findByCodigoUnico(gymDTO.getCodigoUnico());

        if (currentGym.isPresent()) {
            /*Actualizar todos los campos*/
            Gym toUpdate = currentGym.get();
            toUpdate.setNombre(gymDTO.getNombre());
            toUpdate.setDistrito(gymDTO.getDistrito());
            toUpdate.setTarifa_regular_soles(gymDTO.getTarifa_regular_soles());
            toUpdate.setMembresia_premium_soles(gymDTO.getMembresia_premium_soles());
            toUpdate.setCapacidad_maxima(gymDTO.getCapacidad_maxima());
            toUpdate.setHorario(gymDTO.getHorario());
            toUpdate.setServicios(gymDTO.getServicios());
            toUpdate.setTelefono(gymDTO.getTelefono());
            toUpdate.setEmail(gymDTO.getEmail());

            Gym gymActualizar = gymRepository.save(toUpdate);
            return gymMapper.toDTO(gymActualizar);
        }
        return null;
    }

    @Transactional
    public void deleteGym(Integer codigo) {
        if (gymRepository.findByCodigoUnico(codigo).isPresent()) {
            gymRepository.deleteByCodigoUnico(codigo);
        }
    }
}
