package com.tfg.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Ingreso {

    private int id;
    private String concepto;
    private BigDecimal importe;
    private LocalDate fecha;
    private int categoriaId;
    private String categoriaNombre;

    public Ingreso() {
    }

    public Ingreso(int id, String concepto, BigDecimal importe, LocalDate fecha, int categoriaId, String categoriaNombre) {
        this.id = id;
        this.concepto = concepto;
        this.importe = importe;
        this.fecha = fecha;
        this.categoriaId = categoriaId;
        this.categoriaNombre = categoriaNombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public String getCategoriaNombre() {
        return categoriaNombre;
    }

    public void setCategoriaNombre(String categoriaNombre) {
        this.categoriaNombre = categoriaNombre;
    }
}
