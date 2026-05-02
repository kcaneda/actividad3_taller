package com.kennethcaneda.tiendaTh.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@RequiredArgsConstructor
public class Productos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_producto")
    private Integer idMedicamento;

    @Column(name = "nombre_producto")
    @NotBlank(message = "El nombre del medicamento no puede estar vacío")
    @Size(min = 3, max = 60, message = "El nombre debe tener entre 3 y 60 caracteres")
    private String nombreMedicamento;

    @Column(name = "precio")
    @NotNull(message = "El precio de venta no puede ser nulo")
    @Min(value = 1)
    private BigDecimal precioVenta;

    @Column(name = "stock")
    @NotNull(message = "Las unidades disponibles no pueden ser nulas")
    @Min(value = 0)
    private Integer unidadesDisponibles;

    @Column(name = "estado")
    @NotNull(message = "La disponibilidad no puede ir vacía")
    private Boolean disponible;

    public Integer getIdMedicamento() { return idMedicamento; }
    public void setIdMedicamento(Integer idMedicamento) { this.idMedicamento = idMedicamento; }

    // Alias para compatibilidad con Thymeleaf (getters originales)
    public Integer getCodigoProducto() { return idMedicamento; }
    public void setCodigoProducto(Integer v) { this.idMedicamento = v; }

    public String getNombreMedicamento() { return nombreMedicamento; }
    public void setNombreMedicamento(String nombreMedicamento) { this.nombreMedicamento = nombreMedicamento; }

    public String getNombreProducto() { return nombreMedicamento; }
    public void setNombreProducto(String v) { this.nombreMedicamento = v; }

    public BigDecimal getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(BigDecimal precioVenta) { this.precioVenta = precioVenta; }

    public BigDecimal getPrecio() { return precioVenta; }
    public void setPrecio(BigDecimal v) { this.precioVenta = v; }

    public Integer getUnidadesDisponibles() { return unidadesDisponibles; }
    public void setUnidadesDisponibles(Integer unidadesDisponibles) { this.unidadesDisponibles = unidadesDisponibles; }

    public Integer getStock() { return unidadesDisponibles; }
    public void setStock(Integer v) { this.unidadesDisponibles = v; }

    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    public Boolean getEstado() { return disponible; }
    public void setEstado(Boolean v) { this.disponible = v; }
}
