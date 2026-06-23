# Matriz de pruebas

## Pruebas funcionales

| Codigo | Requisito | Objetivo | Pasos | Resultado esperado | Resultado obtenido | Evidencia |
| --- | --- | --- | --- | --- | --- | --- |
| PR-01 | RF-01 | Registrar gasto valido | Rellenar formulario de gastos y guardar | El gasto aparece en la tabla | Correcto | figura-03 |
| PR-02 | RF-02 | Validar gasto incorrecto | Guardar gasto con campos vacios o importe incorrecto | Se muestra error y no se guarda | Correcto | figura-04 |
| PR-03 | RF-03 | Listar gastos | Abrir pestana Gastos | Se muestran gastos guardados | Correcto | figura-01 |
| PR-04 | RF-04 | Filtrar gastos por categoria | Seleccionar categoria y filtrar | Solo aparecen gastos de esa categoria | Correcto | figura-05 |
| PR-05 | RF-05 | Filtrar gastos por fechas | Indicar fecha desde/hasta y filtrar | Solo aparecen gastos del rango | Correcto | figura-05 |
| PR-06 | RF-06 | Borrar gasto | Seleccionar gasto y borrar | El gasto desaparece | Pendiente captura especifica | Pendiente |
| PR-07 | RF-07 | Registrar ingreso valido | Rellenar formulario de ingresos y guardar | El ingreso aparece en la tabla | Correcto | figura-06 |
| PR-08 | RF-08 | Validar ingreso incorrecto | Guardar ingreso con campos vacios o importe incorrecto | Se muestra error y no se guarda | Correcto | figura-07 |
| PR-09 | RF-09 | Listar ingresos | Abrir pestana Ingresos | Se muestran ingresos guardados | Correcto | figura-06 |
| PR-10 | RF-10 | Filtrar ingresos por categoria | Seleccionar categoria y filtrar | Solo aparecen ingresos de esa categoria | Correcto | figura-08 |
| PR-11 | RF-11 | Filtrar ingresos por fechas | Indicar fecha desde/hasta y filtrar | Solo aparecen ingresos del rango | Correcto | figura-08 |
| PR-12 | RF-12 | Borrar ingreso | Seleccionar ingreso y borrar | El ingreso desaparece | Pendiente captura especifica | Pendiente |
| PR-13 | RF-13 | Consultar resumen | Abrir pestana Resumen | Se muestran totales y saldo | Correcto | figura-09 |
| PR-14 | RF-14 | Probar conexion | Pulsar Probar conexion | Se informa de conexion correcta | Correcto | figura-02 |

## Pruebas tecnicas

| Codigo | Objetivo | Pasos | Resultado esperado | Resultado obtenido | Evidencia |
| --- | --- | --- | --- | --- | --- |
| PT-01 | Compilar proyecto | Ejecutar `mvn compile` | `BUILD SUCCESS` | Correcto | figura-10 |
| PT-02 | Crear base de datos | Ejecutar `database/schema.sql` | Tablas creadas | Correcto | figura-11 |
| PT-03 | Revisar estructura | Comprobar paquetes del proyecto | Separacion por capas | Correcto | figura-12 |

## Capturas disponibles

Las capturas se encuentran en `docs/capturas`.

