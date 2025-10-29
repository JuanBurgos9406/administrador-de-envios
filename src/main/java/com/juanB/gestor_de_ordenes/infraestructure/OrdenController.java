package com.juanB.gestor_de_ordenes.infraestructure;

import com.juanB.gestor_de_ordenes.application.dto.OrdenRequestDTO;
import com.juanB.gestor_de_ordenes.application.dto.OrdenResponseDTO;
import com.juanB.gestor_de_ordenes.application.service.IOrdenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
public class OrdenController {

    private final IOrdenService ordenService;

    /**
     * Procesa una nueva orden con el tipo de envío especificado
     */
    @PostMapping
    public ResponseEntity<OrdenResponseDTO> procesarOrden(
            @Valid @RequestBody OrdenRequestDTO ordenRequestDTO,
            @RequestParam String tipoEnvio) {
        OrdenResponseDTO respuesta = ordenService.procesarOrden(ordenRequestDTO, tipoEnvio);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    /**
     * Obtiene todas las órdenes
     */
    @GetMapping
    public ResponseEntity<List<OrdenResponseDTO>> obtenerTodasLasOrdenes() {
        return ResponseEntity.ok(ordenService.obtenerTodasLasOrdenes());
    }

    /**
     * Obtiene una orden por su ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrdenResponseDTO> obtenerOrdenPorId(@PathVariable Long id) {
        OrdenResponseDTO orden = ordenService.obtenerOrdenPorId(id);
        return ResponseEntity.ok(orden);
    }

    /**
     * Actualiza el estado de una orden
     */
    @PutMapping("/{id}/estado")
    public ResponseEntity<OrdenResponseDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> estadoRequest) {
        String estado = estadoRequest.get("estado");
        OrdenResponseDTO ordenActualizada = ordenService.actualizarEstado(id, estado);
        return ResponseEntity.ok(ordenActualizada);
    }

    /**
     * Elimina una orden por su ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id) {
        ordenService.eliminarOrden(id);
        return ResponseEntity.noContent().build();
    }
}
