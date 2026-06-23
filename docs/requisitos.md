# Requisitos de CarteraContenta

## Objetivo general

Desarrollar una aplicacion de escritorio que permita gestionar gastos e ingresos personales mediante una interfaz grafica clara y una base de datos MySQL.

## Alcance

La aplicacion esta orientada a un unico usuario local. Permite registrar, consultar, filtrar y borrar movimientos economicos. No incluye autenticacion, sincronizacion bancaria, multiusuario ni conexion en la nube, ya que estas funciones quedan fuera del alcance de un proyecto academico centrado en JavaFX, JDBC y MySQL.

## Requisitos funcionales

| Codigo | Requisito | Descripcion | Estado |
| --- | --- | --- | --- |
| RF-01 | Registrar gastos | El usuario puede guardar un gasto con concepto, importe, fecha y categoria. | Implementado |
| RF-02 | Validar gastos | El sistema valida campos obligatorios, importe numerico y mayor que cero. | Implementado |
| RF-03 | Listar gastos | El sistema muestra los gastos registrados en una tabla. | Implementado |
| RF-04 | Filtrar gastos por categoria | El usuario puede consultar gastos de una categoria concreta. | Implementado |
| RF-05 | Filtrar gastos por fechas | El usuario puede consultar gastos dentro de un rango de fechas. | Implementado |
| RF-06 | Borrar gastos | El usuario puede eliminar un gasto seleccionado. | Implementado |
| RF-07 | Registrar ingresos | El usuario puede guardar un ingreso con concepto, importe, fecha y categoria. | Implementado |
| RF-08 | Validar ingresos | El sistema valida campos obligatorios, importe numerico y mayor que cero. | Implementado |
| RF-09 | Listar ingresos | El sistema muestra los ingresos registrados en una tabla. | Implementado |
| RF-10 | Filtrar ingresos por categoria | El usuario puede consultar ingresos de una categoria concreta. | Implementado |
| RF-11 | Filtrar ingresos por fechas | El usuario puede consultar ingresos dentro de un rango de fechas. | Implementado |
| RF-12 | Borrar ingresos | El usuario puede eliminar un ingreso seleccionado. | Implementado |
| RF-13 | Consultar resumen | El sistema calcula total de ingresos, total de gastos y saldo disponible. | Implementado |
| RF-14 | Probar conexion | El usuario puede comprobar la conexion con MySQL. | Implementado |

## Requisitos no funcionales

| Codigo | Requisito | Descripcion |
| --- | --- | --- |
| RNF-01 | Usabilidad | La interfaz debe ser clara y organizada por pestanas. |
| RNF-02 | Persistencia | Los datos deben almacenarse en MySQL. |
| RNF-03 | Mantenibilidad | El codigo debe organizarse por capas y paquetes. |
| RNF-04 | Integridad | Los movimientos deben estar asociados a categorias validas. |
| RNF-05 | Seguridad basica | Las consultas deben usar `PreparedStatement`. |
| RNF-06 | Configuracion | Las credenciales deben configurarse fuera del codigo fuente. |
| RNF-07 | Portabilidad | El proyecto debe poder ejecutarse con Java, Maven y MySQL. |

## Reglas de negocio

- El concepto es obligatorio.
- El importe debe ser numerico y mayor que cero.
- La fecha es obligatoria.
- La categoria es obligatoria.
- La fecha desde no puede ser posterior a la fecha hasta.
- El saldo disponible se calcula como ingresos menos gastos.
- No se puede borrar un movimiento si no hay seleccion previa.

