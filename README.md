# CarteraContenta

**Español** · [English](README.en.md)

CarteraContenta es una aplicación de escritorio para la gestión de gastos e ingresos personales, desarrollada como Proyecto Final de DAM con Java, JavaFX, Maven y MySQL.

El objetivo del proyecto es ofrecer una herramienta sencilla para registrar movimientos económicos, clasificarlos por categorías, consultar históricos, aplicar filtros y visualizar un resumen básico de la situación financiera.

![Registro e historial de gastos en CarteraContenta](docs/capturas/readme-gastos.png)

<details>
<summary>Ver el resumen económico</summary>

![Resumen con ingresos, gastos y saldo](docs/capturas/readme-resumen.png)

</details>

## Funcionalidades

- Registro de gastos con concepto, importe, fecha y categoría.
- Registro de ingresos con concepto, importe, fecha y categoría.
- Consulta de gastos e ingresos en tablas independientes.
- Filtros por categoría y por rango de fechas.
- Eliminación de movimientos seleccionados.
- Resumen económico con ingresos, gastos y saldo.
- Validación de formularios y mensajes de aviso.
- Prueba de conexión con MySQL desde la interfaz.

## Tecnologías utilizadas

- Java
- JavaFX
- FXML
- CSS
- Maven
- JDBC
- MySQL

## Arquitectura

La aplicación sigue una estructura por capas:

- `view`: interfaz JavaFX definida con FXML y estilos CSS.
- `controller`: coordinación de eventos y validaciones desde `MainController`.
- `model`: clases de dominio `Gasto`, `Ingreso` y `Categoria`.
- `dao`: acceso a datos mediante el patrón DAO.
- `connection`: gestión centralizada de la conexión JDBC con MySQL.
- `database`: script SQL para crear la base de datos y las tablas.

Flujo principal:

```text
Usuario -> JavaFX/FXML -> MainController -> DAO -> DBConnection -> MySQL
```

## Estructura del proyecto

```text
.
├── config/
│   └── database.example.properties
├── database/
│   └── schema.sql
├── docs/
│   ├── capturas/
│   ├── diagramas-img/
│   ├── requisitos.md
│   ├── casos-uso.md
│   ├── diagramas.md
│   ├── manual-instalacion.md
│   ├── manual-usuario.md
│   └── matriz-pruebas.md
├── src/
│   └── main/
│       ├── java/
│       └── resources/
├── pom.xml
└── README.md
```

## Requisitos previos

- Java compatible con la versión indicada en `pom.xml`.
- Maven.
- MySQL Server.
- MySQL Workbench u otro cliente SQL equivalente.

## Preparación de la base de datos

1. Abrir MySQL Workbench o un cliente SQL.
2. Ejecutar el script `database/schema.sql`.
3. Comprobar que se crea la base de datos `carteracontenta`.
4. Revisar que existen las tablas `categoria`, `gasto` e `ingreso`.

## Configuración de conexión

La aplicación puede leer la conexión desde `config/database.properties`, desde variables de entorno o desde valores por defecto.

Para usar un archivo local:

1. Copiar `config/database.example.properties`.
2. Renombrar la copia como `config/database.properties`.
3. Ajustar usuario y contraseña:

```properties
db.url=jdbc:mysql://localhost:3306/carteracontenta?serverTimezone=UTC
db.user=root
db.password=TU_CONTRASEÑA
```

El archivo real `config/database.properties` está excluido del repositorio para no publicar credenciales personales.

## Compilación

```powershell
mvn compile
```

## Ejecución

```powershell
mvn javafx:run
```

También se puede ejecutar `EJECUTAR_DEMO_APP.bat` en Windows si Java, Maven y MySQL están configurados correctamente.

## Documentación

La carpeta `docs` incluye documentación técnica y material de apoyo:

- Requisitos funcionales y no funcionales.
- Casos de uso.
- Diagramas de clases, entidad-relación, arquitectura, casos de uso y Gantt.
- Manual de instalación.
- Manual de usuario.
- Matriz de pruebas.
- Capturas de la aplicación.

## Alcance

El proyecto se centra en una aplicación local monousuario para gestión básica de economía personal. Funcionalidades como login, multiusuario, sincronización bancaria, exportación avanzada, gráficas o versión móvil quedan fuera del alcance inicial y se plantean como posibles mejoras futuras.

## Autor

Juan Manuel Camacho de la Torre  
Proyecto Final de Desarrollo de Aplicaciones Multiplataforma.
