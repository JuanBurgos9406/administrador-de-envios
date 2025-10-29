package com.juanB.gestor_de_ordenes.application.mapping;

import com.juanB.gestor_de_ordenes.application.dto.OrdenRequestDTO;
import com.juanB.gestor_de_ordenes.application.dto.OrdenResponseDTO;
import com.juanB.gestor_de_ordenes.domain.Orden;
import org.springframework.stereotype.Component;

@Component
public class OrdenMapper {

    public Orden toEntity(OrdenRequestDTO dto) {
        return new Orden(
                dto.getIdEnvio(),
                dto.getEstado(),
                dto.getPeso(),
                dto.getTotal(),
                dto.getMetodoEnvio()
        );
    }
    public OrdenResponseDTO toDTO(Long idEnvio, String estado,Double peso, Double total, String metodoEnvio) {
        return new OrdenResponseDTO.Builder()
                .setIdEnvio(idEnvio)
                .setEstado(estado)
                .setPeso(peso)
                .setTotal(total)
                .setMetodoEnvio(metodoEnvio)
                .build();
    }

}
