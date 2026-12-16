# RenfeCercanias

Proyecto educativo de ejemplo con Java 17, Maven, Spring Boot, Thymeleaf, JdbcTemplate y MySQL.

> Esta web es una maqueta académica no oficial. Los horarios son ficticios y no deben utilizarse para planificar viajes reales.

## 1. Requisitos

- JDK 17 o superior.
- Eclipse con soporte para proyectos Maven y Spring Boot.
- MySQL en funcionamiento.
- Conexión a Internet para cargar las fotografías y algunas fuentes/iconos externos.

## 2. Crear la base de datos

1. Abre MySQL Workbench.
2. Abre el archivo `database/renfe_cercanias.sql`.
3. Ejecuta el script completo.
4. Comprueba que se ha creado la base de datos `renfe_cercanias` y la tabla `trenes`.

Los cuatro campos solicitados (`hora_salida`, `origen`, `hora_llegada`, `destino`) son `VARCHAR`, es decir, texto. La columna `id` es un entero autoincremental que permite ordenar e identificar los registros.

## 3. Importar en Eclipse

1. Descomprime el ZIP en una carpeta de tu equipo.
2. En Eclipse, selecciona **File > Import...**
3. Selecciona **Maven > Existing Maven Projects**.
4. En `Root Directory`, selecciona la carpeta `RenfeCercanias`.
5. Marca el proyecto detectado y pulsa **Finish**.
6. Espera a que Maven descargue las dependencias.

## 4. Configurar MySQL

Abre `src/main/resources/application.properties` y adapta estas dos propiedades a tu instalación:

```properties
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

Si tu usuario no es `root`, escribe el usuario que utilizas habitualmente. Sustituye `TU_PASSWORD` por tu contraseña real. Si MySQL utiliza otro puerto, modifica también la URL JDBC.

## 5. Ejecutar

1. Localiza `RenfeCercaniasApplication.java`.
2. Botón derecho > **Run As > Spring Boot App** (o **Java Application**).
3. Abre el navegador en:

   http://localhost:8080

## 6. ¿Dónde está el SELECT?

El ejercicio principal está en:

`src/main/java/com/ejemplo/renfecercanias/repository/TrenRepository.java`

La consulta es:

```sql
SELECT hora_salida, origen, hora_llegada, destino
FROM trenes
ORDER BY id;
```

`JdbcTemplate` ejecuta la consulta y transforma cada fila en un objeto `Tren`. Después, el controlador envía la lista a Thymeleaf:

```java
model.addAttribute("trenes", trenRepository.obtenerTodos());
```

En `templates/index.html`, Thymeleaf recorre esa lista y pinta una fila por cada tren:

```html
<tr th:each="tren : ${trenes}">
    <td th:text="${tren.horaSalida}"></td>
    <td th:text="${tren.origen}"></td>
    <td th:text="${tren.horaLlegada}"></td>
    <td th:text="${tren.destino}"></td>
</tr>
```

## 7. Estructura del proyecto

```text
RenfeCercanias
├── database
│   └── renfe_cercanias.sql
├── src
│   └── main
│       ├── java/com/ejemplo/renfecercanias
│       │   ├── RenfeCercaniasApplication.java
│       │   ├── controller/InicioController.java
│       │   ├── model/Tren.java
│       │   └── repository/TrenRepository.java
│       └── resources
│           ├── application.properties
│           ├── static/css/estilos.css
│           └── templates/index.html
├── pom.xml
└── README.md
```

## 8. Si aparece un error de conexión

- Comprueba que el servicio MySQL está iniciado.
- Comprueba que has ejecutado el script SQL.
- Revisa usuario, contraseña y puerto en `application.properties`.
- En Eclipse, pulsa botón derecho en el proyecto > **Maven > Update Project**.
- Comprueba que Eclipse está utilizando un JDK 17 o superior.
