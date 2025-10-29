package com.juanB.gestor_de_ordenes.application.service;

import com.juanB.gestor_de_ordenes.application.dto.OrdenRequestDTO;
import com.juanB.gestor_de_ordenes.application.dto.OrdenResponseDTO;
import com.juanB.gestor_de_ordenes.application.mapping.OrdenMapper;
import com.juanB.gestor_de_ordenes.application.strategy.CalculoEnvioStrategy;
import com.juanB.gestor_de_ordenes.domain.OrdenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdenService implements IOrdenService {

    private final OrdenRepository ordenRepository;
    private final OrdenMapper ordenMapper;
    private final Map<String, CalculoEnvioStrategy> calculoEnvioStrategies;

    @Override
    @Transactional
    public OrdenResponseDTO procesarOrden(OrdenRequestDTO ordenRequestDTO, String tipoEnvio) {
        // Validaciones de entrada (DTO ya validado con Bean Validation si viene de Controller)
        if (ordenRequestDTO == null) {
            throw new IllegalArgumentException("El DTO de orden no puede ser nulo");
        }
        if (tipoEnvio == null || tipoEnvio.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de envío no puede ser nulo o vacío");
        }

        // Validación de negocio: verificar que existe una estrategia para el tipo de envío
        CalculoEnvioStrategy strategy = Optional.ofNullable(calculoEnvioStrategies.get(tipoEnvio))
                .orElseGet(() -> calculoEnvioStrategies.values().stream()
                        .filter(s -> s.obtenerMetodoEnvio().equalsIgnoreCase(tipoEnvio))
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Tipo de envío no soportado: " + tipoEnvio)));

        // Calcular costo de envío basado en el peso provisto
        double costoEnvio = strategy.calcularCostoEnvio(ordenRequestDTO.getPeso());

        // Construir entidad a partir del request, ajustando método y total con la estrategia
        var orden = ordenMapper.toEntity(ordenRequestDTO);
        orden.setMetodoEnvio(strategy.obtenerMetodoEnvio());
        orden.setTotal(costoEnvio);

        // Persistir y devolver DTO
        var guardada = ordenRepository.save(orden);
        return ordenMapper.toDTO(
                guardada.getIdEnvio(),
                guardada.getEstado(),
                guardada.getPeso(),
                guardada.getTotal(),
                guardada.getMetodoEnvio()
        );
    }

    @Override
    public OrdenResponseDTO obtenerOrdenPorId(Long ordenId) {
        if (ordenId == null) {
            throw new IllegalArgumentException("El ID de orden no puede ser nulo");
        }
        var orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada con id: " + ordenId));
        return ordenMapper.toDTO(
                orden.getIdEnvio(),
                orden.getEstado(),
                orden.getPeso(),
                orden.getTotal(),
                orden.getMetodoEnvio()
        );
    }

    @Override
    public List<OrdenResponseDTO> obtenerTodasLasOrdenes() {
        return ordenRepository.findAll().stream()
                .map(o -> ordenMapper.toDTO(
                        o.getIdEnvio(),
                        o.getEstado(),
                        o.getPeso(),
                        o.getTotal(),
                        o.getMetodoEnvio()))
                .collect(Collectors.toList());
    }

    @Override
    public OrdenResponseDTO actualizarEstado(Long ordenId, String estado) {
        if (ordenId == null) {
            throw new IllegalArgumentException("El ID de orden no puede ser nulo");
        }
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado no puede ser nulo o vacío");
        }
        var orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada con id: " + ordenId));
        orden.setEstado(estado);
        var actualizada = ordenRepository.save(orden);
        return ordenMapper.toDTO(
                actualizada.getIdEnvio(),
                actualizada.getEstado(),
                actualizada.getPeso(),
                actualizada.getTotal(),
                actualizada.getMetodoEnvio()
        );
    }

    @Override
    public void eliminarOrden(Long ordenId) {
        if (ordenId == null) {
            throw new IllegalArgumentException("El ID de orden no puede ser nulo");
        }
        if (!ordenRepository.existsById(ordenId)) {
            throw new IllegalArgumentException("Orden no encontrada con id: " + ordenId);
        }
        ordenRepository.deleteById(ordenId);
    }
}
