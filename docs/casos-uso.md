# Casos de uso

## Actores

| Actor | Descripcion |
| --- | --- |
| Usuario | Persona que utiliza la aplicacion para gestionar gastos e ingresos. |
| MySQL | Sistema gestor de base de datos donde se almacenan categorias y movimientos. |

## Casos principales

| Codigo | Caso de uso | Actor | Descripcion |
| --- | --- | --- | --- |
| UC-01 | Registrar gasto | Usuario | Guarda un gasto con concepto, importe, fecha y categoria. |
| UC-02 | Consultar gastos | Usuario | Visualiza el historial de gastos almacenados. |
| UC-03 | Filtrar gastos | Usuario | Filtra gastos por categoria o rango de fechas. |
| UC-04 | Borrar gasto | Usuario | Elimina un gasto seleccionado. |
| UC-05 | Registrar ingreso | Usuario | Guarda un ingreso con concepto, importe, fecha y categoria. |
| UC-06 | Consultar ingresos | Usuario | Visualiza el historial de ingresos almacenados. |
| UC-07 | Filtrar ingresos | Usuario | Filtra ingresos por categoria o rango de fechas. |
| UC-08 | Borrar ingreso | Usuario | Elimina un ingreso seleccionado. |
| UC-09 | Consultar resumen | Usuario | Consulta total de ingresos, total de gastos y saldo disponible. |
| UC-10 | Probar conexion | Usuario | Comprueba si la aplicacion conecta correctamente con MySQL. |

## UC-01 Registrar gasto

Precondicion: la aplicacion esta abierta, existe conexion con MySQL y hay categorias de tipo `GASTO`.

Flujo principal:

1. El usuario abre la pestana Gastos.
2. Introduce concepto, importe, fecha y categoria.
3. Pulsa `Guardar gasto`.
4. El sistema valida los datos.
5. El sistema guarda el gasto mediante `GastoDao`.
6. El sistema recarga la tabla y actualiza el resumen.

Flujos alternativos:

- Si falta un dato obligatorio, se muestra un mensaje de error.
- Si el importe no es numerico o no es mayor que cero, el registro no se guarda.

## UC-05 Registrar ingreso

Precondicion: la aplicacion esta abierta, existe conexion con MySQL y hay categorias de tipo `INGRESO`.

Flujo principal:

1. El usuario abre la pestana Ingresos.
2. Introduce concepto, importe, fecha y categoria.
3. Pulsa `Guardar ingreso`.
4. El sistema valida los datos.
5. El sistema guarda el ingreso mediante `IngresoDao`.
6. El sistema recarga la tabla y actualiza el resumen.

## UC-09 Consultar resumen

Precondicion: la aplicacion esta abierta y existe conexion con MySQL.

Flujo principal:

1. El usuario abre la pestana Resumen.
2. El sistema consulta el total de ingresos.
3. El sistema consulta el total de gastos.
4. El sistema calcula el saldo disponible.
5. La interfaz muestra los tres valores.

