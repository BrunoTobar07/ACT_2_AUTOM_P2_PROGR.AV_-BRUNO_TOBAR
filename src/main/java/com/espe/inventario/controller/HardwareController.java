package com.espe.inventario.controller;

import com.espe.inventario.persistence.CategoriaHardware;
import com.espe.inventario.service.HardwareService;
import com.espe.inventario.service.InventarioAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    private final HardwareService hardwareService;
    private final InventarioAIService inventarioAIService;

    public HardwareController(HardwareService hardwareService,
                              InventarioAIService inventarioAIService) {
        this.hardwareService = hardwareService;
        this.inventarioAIService = inventarioAIService;
    }

    @GetMapping("/reporte/imperativo")
    public Map<CategoriaHardware, HardwareService.ReporteCategoria> reporteImperativo() {
        return hardwareService.generarReporteImperativo();
    }

    @GetMapping("/reporte/funcional")
    public Map<CategoriaHardware, HardwareService.ReporteCategoria> reporteFuncional() {
        return hardwareService.generarReporteFuncional();
    }

    @GetMapping("/resumen")
    public String resumenInventario() {
        return inventarioAIService.generarResumenInventario();
    }
}