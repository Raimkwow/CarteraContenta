# Diagramas

Este documento recoge los diagramas principales que deben incorporarse tambien a la memoria final como figuras.

Las versiones SVG listas para insertar o exportar se encuentran en `docs/diagramas-img`.

## Entidad-relacion

Archivo: `docs/diagramas-img/diagrama-er.svg`

```mermaid
erDiagram
    CATEGORIA ||--o{ GASTO : clasifica
    CATEGORIA ||--o{ INGRESO : clasifica
    CATEGORIA {
        int id PK
        varchar nombre UK
        enum tipo
    }
    GASTO {
        int id PK
        varchar concepto
        decimal importe
        date fecha
        int categoria_id FK
    }
    INGRESO {
        int id PK
        varchar concepto
        decimal importe
        date fecha
        int categoria_id FK
    }
```

El diagrama muestra que una categoria puede clasificar muchos gastos o muchos ingresos. Cada movimiento pertenece a una unica categoria mediante `categoria_id`. Las relaciones usan claves foraneas con `ON UPDATE CASCADE` y `ON DELETE RESTRICT`, tal como se define en `database/schema.sql`.

## Clases

Archivo: `docs/diagramas-img/diagrama-clases.svg`

El diagrama de clases muestra la relacion entre `App`, `MainController`, los modelos, los DAOs y `DBConnection`. La clase `MainController` coordina la interfaz y contiene manejadores reales como `handleGuardarGasto`, `handleFiltrarGastos`, `handleBorrarGasto`, `handleGuardarIngreso`, `handleFiltrarIngresos`, `handleBorrarIngreso`, `handleTestConnection` y `actualizarBalance`. Los DAOs reflejan operaciones reales como `findAll`, `findByCategoria`, `findByFiltros`, `getTotal` y `deleteById`.

## Casos de uso

Archivo: `docs/diagramas-img/diagrama-casos-uso.svg`

```mermaid
flowchart LR
    Usuario((Usuario))
    MySQL[(MySQL)]
    Usuario --> A[Registrar gasto]
    Usuario --> B[Consultar gastos]
    Usuario --> C[Filtrar gastos]
    Usuario --> D[Borrar gasto]
    Usuario --> E[Registrar ingreso]
    Usuario --> F[Consultar ingresos]
    Usuario --> G[Filtrar ingresos]
    Usuario --> H[Borrar ingreso]
    Usuario --> I[Consultar resumen]
    Usuario --> J[Probar conexion]
    A --> MySQL
    B --> MySQL
    C --> MySQL
    D --> MySQL
    E --> MySQL
    F --> MySQL
    G --> MySQL
    H --> MySQL
    I --> MySQL
    J --> MySQL
```

El diagrama incluye los casos principales usados directamente por el usuario y tambien dos funciones internas relevantes: validar datos de entrada y actualizar el resumen economico. Estas funciones no son pantallas independientes, pero forman parte del flujo real de guardado, filtrado y recalculo del saldo.

## Arquitectura por capas

Archivo: `docs/diagramas-img/diagrama-arquitectura.svg`

```mermaid
flowchart TD
    Usuario[Usuario] --> Vista[Vista JavaFX / FXML / CSS]
    Vista --> Controlador[MainController]
    Controlador --> Modelos[Modelos: Categoria, Gasto, Ingreso]
    Controlador --> DAOs[DAOs: CategoriaDao, GastoDao, IngresoDao]
    DAOs --> Conexion[DBConnection]
    Conexion --> MySQL[(Base de datos MySQL)]
```

## Gantt

Archivo: `docs/diagramas-img/diagrama-gantt.svg`

```mermaid
gantt
    title Planificacion del proyecto CarteraContenta
    dateFormat  YYYY-MM-DD
    section Analisis
    Definicion de requisitos :a1, 2026-04-01, 3d
    Casos de uso             :a2, after a1, 2d
    section Diseno
    Base de datos            :d1, 2026-04-06, 2d
    Interfaz y arquitectura  :d2, after d1, 3d
    section Implementacion
    Modelos y DAOs           :i1, 2026-04-10, 4d
    Controlador JavaFX       :i2, after i1, 5d
    section Pruebas
    Pruebas y capturas       :p1, 2026-04-19, 4d
    section Documentacion
    Memoria y entrega        :m1, 2026-04-21, 4d
```

El Gantt incluye fechas, duracion aproximada y entregable principal de cada fase: requisitos, diseno, implementacion, pruebas, capturas, documentacion y entrega final.
