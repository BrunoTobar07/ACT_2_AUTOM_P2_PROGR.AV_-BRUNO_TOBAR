package com.espe.inventario.service;

import org.springframework.stereotype.Service;

@Service
public class InventarioAIServiceImpl implements InventarioAIService {

    @Override
    public String generarResumenInventario() {
        return "Resumen generado por IA: El inventario contiene equipos activos agrupados por categoría con análisis de valoración.";
    }
}