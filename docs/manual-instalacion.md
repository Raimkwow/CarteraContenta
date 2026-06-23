# Manual de instalacion

## 1. Requisitos previos

Para ejecutar CarteraContenta se necesita:

- Java instalado.
- Apache Maven instalado.
- MySQL Server instalado y en ejecucion.
- MySQL Workbench u otro cliente SQL.
- El codigo fuente del proyecto.

## 2. Preparar la base de datos

1. Abrir MySQL Workbench.
2. Conectarse al servidor local de MySQL.
3. Abrir el archivo `database/schema.sql`.
4. Ejecutar el script completo.
5. Comprobar que existe la base de datos `carteracontenta`.
6. Comprobar que existen las tablas `categoria`, `gasto` e `ingreso`.

El script crea tambien categorias iniciales para gastos e ingresos.

## 3. Configurar la conexion

1. Copiar el archivo `config/database.example.properties`.
2. Renombrar la copia como `config/database.properties`.
3. Editar los valores:

```properties
db.url=jdbc:mysql://localhost:3306/carteracontenta?serverTimezone=UTC
db.user=root
db.password=TU_CONTRASENA
```

El archivo real con contrasena no debe incluirse en repositorios ni entregas publicas.

## 4. Compilar

Desde la carpeta raiz:

```powershell
mvn compile
```

Resultado esperado: Maven termina con `BUILD SUCCESS`.

## 5. Ejecutar

Desde la carpeta raiz:

```powershell
mvn javafx:run
```

Tambien puede ejecutarse con `EJECUTAR_DEMO_APP.bat` si el entorno esta configurado.

## 6. Comprobacion inicial

1. Abrir la aplicacion.
2. Pulsar `Probar conexion`.
3. Registrar un gasto de prueba.
4. Registrar un ingreso de prueba.
5. Revisar el resumen economico.

## 7. Problemas frecuentes

| Problema | Posible causa | Solucion |
| --- | --- | --- |
| No conecta con MySQL | Servicio detenido | Iniciar MySQL |
| Error de credenciales | Usuario o contrasena incorrectos | Revisar `config/database.properties` |
| No aparecen categorias | No se ejecuto el script SQL | Ejecutar `database/schema.sql` |
| Maven no compila | Java o Maven no estan en PATH | Revisar variables de entorno |

