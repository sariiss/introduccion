package com.sena.introduccion.service;

import com.sena.introduccion.entity.Vehiculo;

import java.util.List;
import java.util.Optional;

public interface VehiculoService {

    Vehiculo registrarVehiculo(Vehiculo vehiculo);

    List<Vehiculo> listarVehiculos();

    Optional<Vehiculo> buscarPorId(Long idV);

    Vehiculo actualizarVehiculo(Long id, Vehiculo vehiculo);

    void eliminarVehiculo(Long id);


}
