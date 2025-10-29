package com.juanB.gestor_de_ordenes.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrdenRequestDTO {
    private Long idEnvio;
    private String estado;
    
    @NotNull(message = "El peso no puede ser nulo")
    @Positive(message = "El peso debe ser mayor que cero")
    private Double peso;
    
    private Double total;
    private String metodoEnvio;

    public Long getIdEnvio() {
        return idEnvio;
    }
    public void setIdEnvio(Long idEnvio) {
        this.idEnvio = idEnvio;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Double getPeso() {
        return peso;
    }
    public void setPeso(Double peso) {
        this.peso = peso;
    }
    public Double getTotal() {
        return total;
    }
    public void setTotal(Double total) {
        this.total = total;
    }
    public String getMetodoEnvio() {
        return metodoEnvio;
    }
    public void setMetodoEnvio(String metodoEnvio) {
        this.metodoEnvio = metodoEnvio;
    }

}
