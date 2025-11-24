package com.sena.introduccion.service.implementacion;

import com.sena.introduccion.entity.Vehiculo;
import com.sena.introduccion.repository.VehiculoRepository;
import com.sena.introduccion.service.VehiculoService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Override
    public Vehiculo registrarVehiculo(Vehiculo vehiculo) {
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public List<Vehiculo> listarVehiculos() {
        return vehiculoRepository.findAll();
    }

    @Override
    public Optional<Vehiculo> buscarPorId(Long idV) {
        return vehiculoRepository.findById(idV);
    }


    @SneakyThrows
    @Override
    public Vehiculo actualizarVehiculo(Long idVehiculo, Vehiculo vehiculo) {

        Vehiculo existente = vehiculoRepository.findById(idVehiculo)
                .orElseThrow(() -> new Exception("Vehiculo con ID " + idVehiculo + " no encontrado"));

        existente.setPlaca(vehiculo.getPlaca());
        existente.setMarca(vehiculo.getMarca());
        existente.setModelo(vehiculo.getModelo());
        existente.setAño(vehiculo.getAño());
        existente.setColor(vehiculo.getColor());

        return vehiculoRepository.save(existente);
    }

    @SneakyThrows
    @Override
    public void eliminarVehiculo(Long idVehiculo) {
        Vehiculo existente = vehiculoRepository.findById(idVehiculo)
                .orElseThrow(() -> new Exception("Vehiculo con ID " + idVehiculo + " no encontrado"));

        vehiculoRepository.delete(existente);
    }
}

