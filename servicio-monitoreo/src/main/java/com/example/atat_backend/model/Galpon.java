package com.example.atat_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name="galpones")
public class Galpon {

    @Id
    private String id;
    private String nombre;
    private String granja;
    private String ubicacion;
    private double latitud;
    private double longitud;
    private double temperatura;
    private double humedad;
    private double umbralAdvertencia;
    private double umbralCritico;
    private LocalDateTime fechaMedicion;

    public Galpon() {
    }

    public Galpon(String nombre,
                  String granja,
                  String ubicacion,
                  double latitud,
                  double longitud,
                  double temperatura,
                  double humedad,
                  double umbralAdvertencia,
                  double umbralCritico,
                  LocalDateTime fechaMedicion) {
        this.nombre = nombre;
        this.granja = granja;
        this.ubicacion = ubicacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.umbralAdvertencia = umbralAdvertencia;
        this.umbralCritico = umbralCritico;
        this.fechaMedicion = fechaMedicion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGranja() {
        return granja;
    }

    public void setGranja(String granja) {
        this.granja = granja;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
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

    public double getUmbralAdvertencia() {
        return umbralAdvertencia;
    }

    public void setUmbralAdvertencia(double umbralAdvertencia) {
        this.umbralAdvertencia = umbralAdvertencia;
    }

    public double getUmbralCritico() {
        return umbralCritico;
    }

    public void setUmbralCritico(double umbralCritico) {
        this.umbralCritico = umbralCritico;
    }

    public LocalDateTime getFechaMedicion() {
        return fechaMedicion;
    }

    public void setFechaMedicion(LocalDateTime fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }
}

