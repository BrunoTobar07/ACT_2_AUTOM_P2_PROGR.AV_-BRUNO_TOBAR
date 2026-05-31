# Inventario de Hardware - Programación Avanzada

## Estudiante

- Bruno Tobar

## Descripción

Este proyecto implementa un sistema de análisis de inventario de hardware utilizando Spring Boot y Java 21.

Se desarrollaron dos soluciones para resolver el mismo problema:

- Paradigma Imperativo
- Paradigma Funcional utilizando Streams

El sistema procesa una colección de 10.000 equipos de hardware y genera reportes agrupados por categoría.

---

## Arquitectura del Proyecto

```text
controller
│
├── HardwareController

service
│
├── HardwareService
├── InventarioAIService
└── InventarioAIServiceImpl

persistence
│
├── HardwareEntity
├── HardwareRepository
├── CategoriaHardware
└── EstadoHardware
```

### Responsabilidades

#### Controller

Expone los endpoints REST para consumir los reportes.

#### Service

Contiene la lógica de negocio y los algoritmos de procesamiento.

#### Persistence

Define entidades, repositorios y enumeraciones del dominio.

#### AI Service

Genera un resumen dinámico del inventario.

---

## Requerimiento Resuelto

A partir de una colección de hardware se debe:

1. Filtrar equipos activos.
2. Filtrar equipos adquiridos en los últimos 5 años.
3. Agrupar por categoría.
4. Calcular valor total por categoría.
5. Calcular promedio de precio.
6. Obtener el equipo más costoso.

---

# Solución Imperativa

Se utilizaron estructuras tradicionales de programación:

- for
- if
- HashMap
- Acumuladores

### Ventajas

- Fácil de entender para programadores principiantes.
- Permite control detallado del flujo.

### Desventajas

- Mayor cantidad de código.
- Menor legibilidad cuando aumenta la complejidad.

---

# Solución Funcional

Se utilizó la API Streams de Java:

- stream()
- filter()
- groupingBy()
- collect()
- reduce()
- max()

### Ventajas

- Código más compacto.
- Mayor expresividad.
- Facilita operaciones sobre colecciones.

### Desventajas

- Curva de aprendizaje más alta.
- Puede resultar menos intuitivo para desarrolladores sin experiencia en programación funcional.

---

## Comparación de Enfoques

| Aspecto | Imperativo | Funcional |
|----------|------------|------------|
| Paradigma | Basado en instrucciones paso a paso | Basado en operaciones sobre colecciones de datos |
| Estructuras principales | for, if, HashMap, acumuladores | Stream, filter, collect, groupingBy, reduce, max |
| Cantidad de código | Mayor | Menor |
| Legibilidad | Buena en problemas simples | Alta en procesamiento de colecciones |
| Mantenimiento | Requiere más modificaciones al crecer el código | Más fácil de extender y mantener |
| Escalabilidad | Media | Alta |
| Reutilización | Menor | Mayor |
| Procesamiento de datos | Manual mediante ciclos | Declarativo mediante Streams |
| Agrupación por categoría | Implementada con HashMap | Implementada con Collectors.groupingBy() |
| Cálculo de totales | Acumuladores manuales | reduce() |
| Cálculo de promedios | Operaciones manuales | Operaciones sobre Streams |
| Obtención del equipo más caro | Comparación explícita con if | max() + Comparator |
| Uso de Optional | No aplica | Sí, mediante orElse() |
| Complejidad de desarrollo | Baja | Media |
| Curva de aprendizaje | Más sencilla | Requiere conocer programación funcional |
| Rendimiento obtenido | Muy similar al funcional | Muy similar al imperativo |
| Adecuado para proyectos modernos | Sí | Altamente recomendado |

---

## Endpoints

### Reporte Imperativo

```http
GET /api/hardware/reporte/imperativo
```

### Reporte Funcional

```http
GET /api/hardware/reporte/funcional
```

### Resumen IA

```http
GET /api/hardware/resumen
```

---

## Tecnologías Utilizadas

- Java 21
- Spring Boot 4
- Gradle
- Spring Web
- Spring Data JPA

---

## Ejecución

### Compilar

```bash
gradlew build
```

### Ejecutar

```bash
gradlew bootRun
```

---

## Conclusiones

El paradigma imperativo permite un control detallado del proceso mediante estructuras tradicionales como ciclos y condicionales. Sin embargo, requiere una mayor cantidad de código y puede dificultar el mantenimiento en aplicaciones grandes.

El paradigma funcional ofrece una solución más moderna y expresiva mediante Streams, reduciendo significativamente la complejidad del código. Esto mejora la legibilidad y facilita la evolución del software, especialmente en aplicaciones que procesan grandes volúmenes de datos.
