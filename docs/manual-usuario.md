# Manual de usuario

## 1. Pantalla principal

CarteraContenta se organiza en tres pestanas:

- Gastos.
- Ingresos.
- Resumen.

La parte inferior de la ventana muestra mensajes de estado para informar de operaciones correctas o errores.

## 2. Registrar gasto

1. Abrir la pestana `Gastos`.
2. Introducir concepto.
3. Introducir importe.
4. Seleccionar fecha.
5. Seleccionar categoria.
6. Pulsar `Guardar gasto`.

Si los datos son correctos, el gasto se guarda en la base de datos y aparece en la tabla.

## 3. Filtrar gastos

El usuario puede filtrar gastos por categoria o por rango de fechas. Si la fecha desde es posterior a la fecha hasta, la aplicacion muestra un mensaje de error.

## 4. Borrar gasto

1. Seleccionar un gasto en la tabla.
2. Pulsar `Borrar seleccionado`.
3. Comprobar que desaparece del historial.

Si no hay seleccion, la aplicacion avisa al usuario.

## 5. Registrar ingreso

1. Abrir la pestana `Ingresos`.
2. Introducir concepto.
3. Introducir importe.
4. Seleccionar fecha.
5. Seleccionar categoria.
6. Pulsar `Guardar ingreso`.

## 6. Filtrar ingresos

El usuario puede filtrar ingresos por categoria o por rango de fechas, igual que en la seccion de gastos.

## 7. Borrar ingreso

1. Seleccionar un ingreso en la tabla.
2. Pulsar `Borrar seleccionado`.
3. Comprobar que desaparece del historial.

## 8. Resumen economico

La pestana `Resumen` muestra:

- Total de ingresos.
- Total de gastos.
- Saldo disponible.

El saldo se calcula como ingresos menos gastos.

## 9. Validaciones

La aplicacion valida:

- Concepto obligatorio.
- Importe numerico.
- Importe mayor que cero.
- Fecha obligatoria.
- Categoria obligatoria.
- Rango de fechas coherente.

