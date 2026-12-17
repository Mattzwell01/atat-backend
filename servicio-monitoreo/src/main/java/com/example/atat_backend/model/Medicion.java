package com.example.atat_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "mediciones")
public class Medicion {
    @Id
    private String id;
    private String galponId;
    private double temperatura;
    private double humedad;
    private LocalDateTime fechaMedicion;

    public Medicion() {
    }

    public Medicion(String galponId,
                    double temperatura,
                    double humedad,
                    LocalDateTime fechaMedicion) {
        this.galponId = galponId;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fechaMedicion = fechaMedicion;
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

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getHumedad() {
        return humedad;
    }

    public void setHumedad(double humedad) {
        this.humedad = humedad;
    }

    public LocalDateTime getFechaMedicion() {
        return fechaMedicion;
    }

    public void setFechaMedicion(LocalDateTime fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }
}