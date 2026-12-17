package com.atat.identidad.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Codigo de un solo uso para la recuperacion de contraseña.
 */
@Entity
@Table(name = "codigos_recuperacion")
public class CodigoRecuperacion {

    @Id
    private String id;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String codigo;
    @Column(nullable = false)
    private String expiraEn;
    private boolean usado;

    public CodigoRecuperacion() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getExpiraEn() {
        return expiraEn;
    }

    public void setExpiraEn(String expiraEn) {
        this.expiraEn = expiraEn;
    }

    public boolean isUsado() {
        return usado;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }
}
