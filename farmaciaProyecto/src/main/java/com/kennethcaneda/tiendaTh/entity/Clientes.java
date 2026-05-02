package com.kennethcaneda.tiendaTh.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@AllArgsConstructor
@RequiredArgsConstructor
public class Clientes {
    @Id
    @Column(name = "dpi_cliente")
    @NotNull(message = "El DPI no puede estar vacío")
    private Long numAfiliacion;

    @Column(name = "nombre_cliente")
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 60, message = "El nombre debe tener entre 3 y 60 caracteres")
    private String primerNombre;

    @Column(name = "apellido_cliente")
    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 3, max = 60, message = "El apellido debe tener entre 3 y 60 caracteres")
    private String primerApellido;

    @Column(name = "direccion")
    @NotBlank(message = "La dirección no puede estar vacía")
    @Size(min = 5, max = 100, message = "La dirección debe tener entre 5 y 100 caracteres")
    private String domicilio;

    @Column(name = "estado")
    private Boolean activo;

    public Long getNumAfiliacion() { return numAfiliacion; }
    public void setNumAfiliacion(Long v) { this.numAfiliacion = v; }
    public Long getDpiCliente() { return numAfiliacion; }
    public void setDpiCliente(Long v) { this.numAfiliacion = v; }

    public String getPrimerNombre() { return primerNombre; }
    public void setPrimerNombre(String v) { this.primerNombre = v; }
    public String getNombreCliente() { return primerNombre; }
    public void setNombreCliente(String v) { this.primerNombre = v; }

    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(String v) { this.primerApellido = v; }
    public String getApellidoCliente() { return primerApellido; }
    public void setApellidoCliente(String v) { this.primerApellido = v; }

    public String getDomicilio() { return domicilio; }
    public void setDomicilio(String v) { this.domicilio = v; }
    public String getDireccion() { return domicilio; }
    public void setDireccion(String v) { this.domicilio = v; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean v) { this.activo = v; }
    public Boolean getEstado() { return activo; }
    public void setEstado(Boolean v) { this.activo = v; }
}
