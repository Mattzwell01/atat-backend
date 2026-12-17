package com.example.atat_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Accion registrada por un operario en terreno (incidencia, mantenci&#243;n, control de clima).
 */
@Entity
@Table(name = "eventos")
public class Evento {

    @Id
    private String id;
    private String galponId;
    private String galponNombre;
    private String tipo;
    private String descripcion;
    private String responsable;
    private double temperatura;
    private String fechaRegistro;

    public Evento() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGalponId() {
        return galponId;
    }

    public void setGalponId(String galponId) {
        this.galponId = galponId;
    }

    public String getGalponNombre() {
        return galponNombre;
    }

    public void setGalponNombre(String galponNombre) {
        this.galponNombre = galponNombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
