package com.espe.inventario.service;

import com.espe.inventario.persistence.CategoriaHardware;
import com.espe.inventario.persistence.EstadoHardware;
import com.espe.inventario.persistence.HardwareEntity;
import com.espe.inventario.persistence.HardwareRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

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

    public Map<CategoriaHardware, ReporteCategoria> generarReporteImperativo() {
        List<HardwareEntity> equipos = generarDatosPrueba();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        Map<CategoriaHardware, BigDecimal> totales = new HashMap<>();
        Map<CategoriaHardware, Integer> cantidades = new HashMap<>();
        Map<CategoriaHardware, HardwareEntity> masCaros = new HashMap<>();

        for (HardwareEntity equipo : equipos) {
            if (equipo.getEstado() == EstadoHardware.ACTIVO
                    && !equipo.getFechaCompra().isBefore(fechaLimite)) {

                CategoriaHardware categoria = equipo.getCategoria();

                BigDecimal totalActual = totales.getOrDefault(categoria, BigDecimal.ZERO);
                totales.put(categoria, totalActual.add(equipo.getPrecio()));

                int cantidadActual = cantidades.getOrDefault(categoria, 0);
                cantidades.put(categoria, cantidadActual + 1);

                HardwareEntity equipoActualMasCaro = masCaros.get(categoria);
                if (equipoActualMasCaro == null
                        || equipo.getPrecio().compareTo(equipoActualMasCaro.getPrecio()) > 0) {
                    masCaros.put(categoria, equipo);
                }
            }
        }

        Map<CategoriaHardware, ReporteCategoria> reporte = new HashMap<>();

        for (CategoriaHardware categoria : totales.keySet()) {
            BigDecimal total = totales.get(categoria);
            int cantidad = cantidades.get(categoria);

            BigDecimal promedio = total.divide(
                    BigDecimal.valueOf(cantidad),
                    2,
                    RoundingMode.HALF_UP
            );

            reporte.put(categoria, new ReporteCategoria(
                    categoria,
                    total,
                    promedio,
                    masCaros.get(categoria)
            ));
        }

        return reporte;
    }

    public Map<CategoriaHardware, ReporteCategoria> generarReporteFuncional() {
        List<HardwareEntity> equipos = generarDatosPrueba();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        Map<CategoriaHardware, List<HardwareEntity>> agrupados = equipos.stream()
                .filter(equipo -> equipo.getEstado() == EstadoHardware.ACTIVO)
                .filter(equipo -> !equipo.getFechaCompra().isBefore(fechaLimite))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria));

        return agrupados.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> {
                            List<HardwareEntity> lista = entry.getValue();

                            BigDecimal total = lista.stream()
                                    .map(HardwareEntity::getPrecio)
                                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                            BigDecimal promedio = total.divide(
                                    BigDecimal.valueOf(lista.size()),
                                    2,
                                    RoundingMode.HALF_UP
                            );

                            HardwareEntity masCaro = lista.stream()
                                    .max(Comparator.comparing(HardwareEntity::getPrecio))
                                    .orElse(null);

                            return new ReporteCategoria(
                                    entry.getKey(),
                                    total,
                                    promedio,
                                    masCaro
                            );
                        }
                ));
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