package com.anarkia.games.dto;

public class VentaTicketDTO {

    private String nombreCliente;
    private String tipoTicket;
    private String eventoNombre; // <-- ¡AÑADIDO!
    private Long totalComprado;

    // CONSTRUCTOR CORREGIDO: Ahora acepta 4 parámetros
    public VentaTicketDTO(String nombreCliente, String tipoTicket, String eventoNombre, Long totalComprado) {
        this.nombreCliente = nombreCliente;
        this.tipoTicket = tipoTicket;
        this.eventoNombre = eventoNombre; // <-- Inicialización del nuevo campo
        this.totalComprado = totalComprado;
    }

    // Getters
    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getTipoTicket() {
        return tipoTicket;
    }

    // NUEVO GETTER para el nombre del evento
    public String getEventoNombre() {
        return eventoNombre;
    }

    public Long getTotalComprado() {
        return totalComprado;
    }
}