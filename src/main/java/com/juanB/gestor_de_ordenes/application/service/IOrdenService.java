package com.juanB.gestor_de_ordenes.application.service;

import com.juanB.gestor_de_ordenes.application.dto.OrdenRequestDTO;
import com.juanB.gestor_de_ordenes.application.dto.OrdenResponseDTO;

import java.util.List;

public interface IOrdenService {

    OrdenResponseDTO procesarOrden(OrdenRequestDTO ordenRequestDTO, String tipoEnvio);
    OrdenResponseDTO obtenerOrdenPorId(Long ordenId);
    List<OrdenResponseDTO> obtenerTodasLasOrdenes();
    OrdenResponseDTO actualizarEstado(Long ordenId, String estado);
    void eliminarOrden(Long ordenId);
}
