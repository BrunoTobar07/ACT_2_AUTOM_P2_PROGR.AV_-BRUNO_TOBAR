package com.espe.inventario.service;

import com.espe.inventario.persistence.CategoriaHardware;
import com.espe.inventario.persistence.EstadoHardware;
import com.espe.inventario.persistence.HardwareEntity;
import com.espe.inventario.persistence.HardwareRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class HardwareService {

    private final HardwareRepository hardwareRepository;

    public HardwareService(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    public List<HardwareEntity> generarDatosPrueba() {
        List<HardwareEntity> equipos = new ArrayList<>();
        CategoriaHardware[] categorias = CategoriaHardware.values();

        for (int i = 1; i <= 10000; i++) {
            equipos.add(new HardwareEntity(
                    null,
                    "Equipo-" + i,
                    categorias[i % categorias.length],
                    BigDecimal.valueOf(500 + (i % 4500)),
                    LocalDate.now().minusYears(i % 8),
                    i % 5 == 0 ? EstadoHardware.DEBAJA : EstadoHardware.ACTIVO
            ));
        }

        return equipos;
    }

    public static class ReporteCategoria {

        private CategoriaHardware categoria;
        private BigDecimal valorTotal;
        private BigDecimal promedioPrecio;
        private HardwareEntity equipoMasCaro;

        public ReporteCategoria(CategoriaHardware categoria,
                                BigDecimal valorTotal,
                                BigDecimal promedioPrecio,
                                HardwareEntity equipoMasCaro) {
            this.categoria = categoria;
            this.valorTotal = valorTotal;
            this.promedioPrecio = promedioPrecio;
            this.equipoMasCaro = equipoMasCaro;
        }

        public CategoriaHardware getCategoria() {
            return categoria;
        }

        public BigDecimal getValorTotal() {
            return valorTotal;
        }

        public BigDecimal getPromedioPrecio() {
            return promedioPrecio;
        }

        public HardwareEntity getEquipoMasCaro() {
            return equipoMasCaro;
        }
    }
}