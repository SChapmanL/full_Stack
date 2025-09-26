package com.firstCRUD.firstCRUD.Gym;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GymRepository extends JpaRepository<Gym, Integer> {

    void deleteByCodigoUnico(Integer codigoUnico);
    Optional<Gym> findByCodigoUnico(Integer codigoUnico);
    List<Gym> findByNombre(String nombre);
    List<Gym> findByDistrito(String distrito);
    List<Gym> findByEmail(String email);

}
