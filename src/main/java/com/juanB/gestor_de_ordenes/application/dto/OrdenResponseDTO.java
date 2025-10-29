package com.juanB.gestor_de_ordenes.application.dto;

public class OrdenResponseDTO {
    private final Long idEnvio;
    private final String estado;
    private final Double peso;
    private final Double total;
    private final String metodoEnvio;

    private OrdenResponseDTO(Builder builder) {
        this.idEnvio = builder.idEnvio;
        this.estado = builder.estado;
        this.peso = builder.peso;
        this.total = builder.total;
        this.metodoEnvio = builder.metodoEnvio;
    }
    public Long getId()
        {
            return idEnvio;
        }

    public String getEstado()
        {
            return estado;
        }

    public double getPeso()
    {
        return peso;
    }
    public double getTotalCosto()
    {
        return total;
    }
    public String getMetodoEnvio()
    {
        return metodoEnvio;
    }

    public static class Builder {
        private Long idEnvio;
        private String estado;
        private Double peso;
        private Double total;
        private String metodoEnvio;

        public Builder setIdEnvio(Long idEnvio) {
            this.idEnvio = idEnvio;
            return this;
        }

        public Builder setEstado(String estado) {
            this.estado = estado;
            return this;
        }
        public Builder setPeso(Double peso) {
            this.peso = peso;
            return this;
        }

        public Builder setTotal(Double total) {
            this.total = total;
            return this;
        }

        public Builder setMetodoEnvio(String metodoEnvio) {
            this.metodoEnvio = metodoEnvio;
            return this;
        }

        public OrdenResponseDTO build() {
            return new OrdenResponseDTO(this);
        }
    }
}
