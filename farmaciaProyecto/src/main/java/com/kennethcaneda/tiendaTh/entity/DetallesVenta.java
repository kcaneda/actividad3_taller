package com.kennethcaneda.tiendaTh.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name = "detalles_venta")
public class DetallesVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_detalle_venta")
    private Integer idLineaDespacho;

    @Column(name = "cantidad")
    @NotNull(message = "Las unidades recetadas no pueden ser nulas")
    @Min(value = 1)
    private Integer unidadesRecetadas;

    @NotNull(message = "El precio por unidad no puede ser nulo")
    @Min(value = 1)
    @Column(name = "precio_unitario")
    private BigDecimal precioPorUnidad;

    @Column(name = "subtotal")
    @NotNull(message = "El importe parcial no puede ser nulo")
    @Min(value = 1)
    private Double importeParcial;

    @Column(name = "productos_codigo_producto")
    @NotNull(message = "El código del medicamento no puede ser nulo")
    @Min(value = 1)
    private Integer productosCodigoProducto;

    @Column(name = "ventas_codigo_venta")
    @NotNull(message = "El número de despacho no puede ser nulo")
    @Min(value = 1)
    private Integer ventasCodigoVenta;

    // Alias
    public Integer getIdLineaDespacho() { return idLineaDespacho; }
    public void setIdLineaDespacho(Integer v) { this.idLineaDespacho = v; }
    public Integer getCodigoDetalleVenta() { return idLineaDespacho; }
    public void setCodigoDetalleVenta(Integer v) { this.idLineaDespacho = v; }

    public Integer getUnidadesRecetadas() { return unidadesRecetadas; }
    public void setUnidadesRecetadas(Integer v) { this.unidadesRecetadas = v; }
    public Integer getCantidad() { return unidadesRecetadas; }
    public void setCantidad(Integer v) { this.unidadesRecetadas = v; }

    public BigDecimal getPrecioPorUnidad() { return precioPorUnidad; }
    public void setPrecioPorUnidad(BigDecimal v) { this.precioPorUnidad = v; }
    public BigDecimal getPrecioUnitario() { return precioPorUnidad; }
    public void setPrecioUnitario(BigDecimal v) { this.precioPorUnidad = v; }

    public Double getImporteParcial() { return importeParcial; }
    public void setImporteParcial(Double v) { this.importeParcial = v; }
    public Double getSubtotal() { return importeParcial; }
    public void setSubtotal(Double v) { this.importeParcial = v; }

    public Integer getProductosCodigoProducto() { return productosCodigoProducto; }
    public void setProductosCodigoProducto(Integer v) { this.productosCodigoProducto = v; }

    public Integer getVentasCodigoVenta() { return ventasCodigoVenta; }
    public void setVentasCodigoVenta(Integer v) { this.ventasCodigoVenta = v; }
}
