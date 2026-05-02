package com.kennethcaneda.tiendaTh.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@RequiredArgsConstructor
public class Ventas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_venta")
    private Integer numDespacho;

    @Column(name = "fecha_venta")
    @PastOrPresent(message = "Ingrese una fecha válida")
    private LocalDate fechaDespacho;

    @Column(name = "total")
    @NotNull(message = "El monto total no puede ser nulo")
    @Min(value = 1)
    private BigDecimal montoTotal;

    @Column(name = "estado")
    private Boolean procesado;

    @Column(name = "clientes_dpi_cliente")
    @NotNull(message = "El número de afiliación del paciente no puede ser nulo")
    private Long clientesDpiCliente;

    @Column(name = "usuarios_codigo_usuario")
    @NotNull(message = "El código del farmacéutico no puede ser nulo")
    private Integer usuariosCodigoUsuario;

    // Alias
    public Integer getNumDespacho() { return numDespacho; }
    public void setNumDespacho(Integer v) { this.numDespacho = v; }
    public Integer getCodigoVenta() { return numDespacho; }
    public void setCodigoVenta(Integer v) { this.numDespacho = v; }

    public LocalDate getFechaDespacho() { return fechaDespacho; }
    public void setFechaDespacho(LocalDate v) { this.fechaDespacho = v; }
    public LocalDate getFechaVenta() { return fechaDespacho; }
    public void setFechaVenta(LocalDate v) { this.fechaDespacho = v; }

    public BigDecimal getMontoTotal() { return montoTotal; }
    public void setMontoTotal(BigDecimal v) { this.montoTotal = v; }
    public BigDecimal getTotal() { return montoTotal; }
    public void setTotal(BigDecimal v) { this.montoTotal = v; }

    public Boolean getProcesado() { return procesado; }
    public void setProcesado(Boolean v) { this.procesado = v; }
    public Boolean getEstado() { return procesado; }
    public void setEstado(Boolean v) { this.procesado = v; }

    public Long getClientesDpiCliente() { return clientesDpiCliente; }
    public void setClientesDpiCliente(Long v) { this.clientesDpiCliente = v; }

    public Integer getUsuariosCodigoUsuario() { return usuariosCodigoUsuario; }
    public void setUsuariosCodigoUsuario(Integer v) { this.usuariosCodigoUsuario = v; }
}
