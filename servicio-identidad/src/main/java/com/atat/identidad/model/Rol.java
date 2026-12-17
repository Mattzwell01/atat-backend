package com.atat.identidad.model;

/**
 * Roles del sistema ATAT. Cada rol tiene privilegios distintos sobre la operacion.
 */
public enum Rol {

    OPERARIO("Operario",
            "Consulta el estado de los galpones y registra acciones en terreno"),

    SUPERVISOR("Supervisor",
            "Revisa alertas, las resuelve y configura los limites de advertencia y critico"),

    JEFATURA("Jefatura",
            "Accede al resumen de la granja para apoyar la toma de decisiones"),

    ADMINISTRADOR("Administrador",
            "Administra galpones y usuarios del sistema");

    private final String etiqueta;
    private final String descripcion;

    Rol(String etiqueta, String descripcion) {
        this.etiqueta = etiqueta;
        this.descripcion = descripcion;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
