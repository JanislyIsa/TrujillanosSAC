# TrujillanosSAC — Backend REST

**Java 21** · **Spring Boot 4.0.7** · **Oracle Database** · **JWT**

API de El Trujillano para controlar el catálogo, el stock y los movimientos de inventario, gestionar solicitudes y compras a proveedores, y atender pedidos y pagos de la tienda. Inventario, compras y ventas trabajan con el mismo esquema Oracle. Esto permite, por ejemplo, descontar el stock al crear un pedido y devolverlo si el pedido vence.

| Dato | Información |
| --- | --- |
| Equipo | [Autores y aportes comprobados en Git](#autores). Nómina académica pendiente. |
| Curso | Lenguaje de Programación II · Ingeniería de Sistemas · UPeU · Ciclo IV · 2026-2 |
| Docente | Benjamin David Reyna Barreto |
| Frontend | [TrujillanosSAC-Frontend](https://github.com/JanislyIsa/TrujillanosSAC-Frontend), con tienda, panel de empleados y portal de proveedores |
| Video de demostración | Enlace pendiente de incorporar |
| Versión | `0.0.1-SNAPSHOT`, declarada en [pom.xml](pom.xml) |

## Contenido

1. [Tecnologías](#tecnologías)
2. [Arquitectura](#arquitectura)
3. [Módulos y endpoints](#módulos-y-endpoints)
4. [Requisitos](#requisitos)
5. [Ejecución en desarrollo](#ejecución-en-desarrollo)
6. [Variables de entorno](#variables-de-entorno)
7. [Despliegue](#despliegue)
8. [Usuarios de prueba](#usuarios-de-prueba)
9. [Manejo de errores y logs](#manejo-de-errores-y-logs)
10. [Calidad del código](#calidad-del-código)
11. [Documentación y evidencias](#documentación-y-evidencias)
12. [Versiones](#versiones)
13. [Autores](#autores)

## Tecnologías

| Componente | Versión | Uso |
| --- | --- | --- |
| Java | 21 | Lenguaje y versión objetivo de compilación. |
| Spring Boot | 4.0.7 | Web MVC, validación, seguridad, correo y acceso a datos. |
| Spring Security y JJWT | 7.0.6 / 0.12.6 | Autenticación JWT y controles de acceso. |
| Spring Data JPA, Hibernate y HikariCP | Gestionadas por Spring Boot | Persistencia, validación del esquema y pool de conexiones. |
| Oracle Database y JDBC | Esquema compatible con 19c, 21c y 23ai. Driver `ojdbc11` | Base de datos de la aplicación. |
| SpringDoc OpenAPI | 3.2.0 | Especificación de la API y Swagger UI en desarrollo. |
| Spring Mail y Thymeleaf | Gestionadas por Spring Boot | Envío y plantillas de correos. |
| Maven Wrapper y JaCoCo | Maven 3.9.16 / JaCoCo 0.8.14 | Compilación, pruebas y cobertura. |
| JUnit Jupiter, Mockito y H2 | Gestionadas por Spring Boot | Pruebas de servicios, API y persistencia. H2 se usa en pruebas. |

Las dependencias están en [pom.xml](pom.xml). La versión de Maven está fijada en [maven-wrapper.properties](.mvn/wrapper/maven-wrapper.properties).

## Arquitectura

**Nivel 2 del modelo C4 · Diagrama de contenedores**

```mermaid
flowchart LR
    empleados["Personal · almacén, compras y administración"]
    clientes["Clientes · catálogo y pedidos"]
    proveedores["Proveedores · solicitudes y cotizaciones"]

    subgraph sistema["TrujillanosSAC"]
        web["Frontend · Angular<br/>Tienda, panel de empleados y portal de proveedores"]
        api["Backend · Java 21 y Spring Boot<br/>API REST, reglas de negocio y seguridad"]
        db[("Oracle Database<br/>Usuarios, inventario, compras y ventas")]
    end

    culqi["Culqi · pasarela de pago"]
    smtp["Servidor SMTP · correo"]

    empleados --> web
    clientes --> web
    proveedores --> web
        web -->|"REST /api/v1 · JSON y JWT Bearer"| api
    api -->|"JPA / JDBC"| db
    api -->|"API de cargos"| culqi
    api -->|"SMTP"| smtp
```

Angular y Spring Boot se ejecutan y versionan en repositorios independientes. El frontend usa el catálogo y las operaciones de la API REST. Spring Security comprueba el JWT y, según la ruta, el rol, el permiso o la propiedad del recurso. Los servicios aplican las reglas de negocio y los repositorios guardan los datos en Oracle.

```text
src/main/java/com/example/TrujillanosSAC/
├── Config/       Seguridad de la API, CORS y OpenAPI
├── auth/         Inicio de sesión, registro, JWT y gestión de contraseñas
├── usuarios/     Cuentas, personas, empleados, clientes y proveedores
├── inventario/   Catálogo, stock, movimientos, alertas y solicitudes
├── compras/      Cotizaciones, órdenes, comprobantes y pagos a proveedores
├── ventas/       Catálogo público, pedidos, pagos, comprobantes y reportes
├── Dto/          Contratos compartidos
├── exception/    Manejo general de errores
├── Service/      Interfaces de servicios compartidos
└── ServiceImpl/  Implementaciones de servicios compartidos
```

Dentro de cada módulo se encuentran sus controladores, DTO, servicios, modelos o entidades y repositorios. La organización exacta depende del módulo. El [diseño de inventario](docs/inventario/conformidad-diagramas.md) describe sus clases, secuencias y requisitos funcionales.

## Módulos y endpoints

La API usa la base `/api/v1`. Para rutas protegidas, envía `Authorization: Bearer <token>`. Los accesos de las tablas indican lo que verifica el backend.

| Módulo | Rutas principales | Acceso |
| --- | --- | --- |
| Autenticación | `POST /api/v1/auth/login`, `POST /api/v1/auth/registro`, `POST /api/v1/auth/olvide-clave`, `POST /api/v1/auth/restablecer-clave` | Público. La recuperación se dirige a clientes con correo registrado. |
| Contraseña | `POST /api/v1/auth/cambiar-clave` | JWT y contraseña actual. |
| Usuarios | `GET` y `POST /api/v1/usuarios/{recurso}`. `GET`, `PUT` y `DELETE /api/v1/usuarios/{recurso}/{id}` | JWT de empleado con cargo `ADMIN` o `ADMINISTRADOR`. |

Los recursos de usuarios son `cuentas`, `personas`, `clientes`, `empleados`, `proveedores`, `roles`, `cargos` y `tipos-documento`. También existen `GET /api/v1/usuarios/personas/buscar?numeroDocumento=...` y `PUT /api/v1/usuarios/cuentas/{id}/roles`.

[AdminAccessServiceImpl](src/main/java/com/example/TrujillanosSAC/ServiceImpl/AdminAccessServiceImpl.java) resuelve `@adminAccess` y comprueba el cargo del empleado autenticado. La prueba de integración verifica acceso para un administrador y HTTP 403 para almacenero y cliente.

### Inventario

Prefijo `/api/v1/inventario`. Las rutas exigen el rol `EMPLEADO`.

| Función | Rutas relativas al prefijo |
| --- | --- |
| Productos e insumos | `GET` y `POST /productos` y `/insumos`. `GET`, `PUT` y `DELETE` sobre cada recurso con `/{id}`. |
| Stock y datos del catálogo | `GET /stock`, `GET /catalogos`, `GET /proveedores`, `POST /imagenes` con el campo multipart `archivo`. |
| Movimientos | `GET` y `POST /movimientos`, `GET /movimientos/{id}`, `GET /movimientos/{id}/comprobante`. |
| Alertas y notificaciones | `GET /alertas`, `POST /alertas/monitorear`, `GET /notificaciones`, `PATCH /notificaciones/{id}/leida`. |
| Solicitudes de compra | `GET` y `POST /solicitudes-compra`, `GET /solicitudes-compra/{id}`, `GET /solicitudes-compra/faltantes`, `POST /solicitudes-compra/automatica`. |

Consulta la [guía de inventario](docs/inventario/README.md) y su [especificación OpenAPI](docs/inventario/openapi.json).

### Compras

Prefijo `/api/v1/compras`. Estas rutas verifican permisos `COMPRAS_*`.

| Función | Rutas relativas al prefijo | Permiso |
| --- | --- | --- |
| Crear cotización | `POST /cotizaciones` | `COMPRAS_COTIZACIONES_CREAR` |
| Consultar cotizaciones | `GET /cotizaciones`, `/cotizaciones/resumen`, `/cotizaciones/{id}`, `/cotizaciones/solicitud/{solicitudId}` | `COMPRAS_COTIZACIONES_VER_TODAS` |
| Portal del proveedor | `GET /cotizaciones/mias`, `/cotizaciones/mias/resumen`, `/proveedor/solicitudes`, `/proveedor/solicitudes/{id}`, `/proveedor/ordenes` | `COMPRAS_COTIZACIONES_VER_PROPIAS` |
| Gestionar cotizaciones | `PATCH /cotizaciones/{id}/aceptar`, `PATCH /cotizaciones/{id}/rechazar`, `DELETE /cotizaciones/{id}` | `COMPRAS_COTIZACIONES_GESTIONAR` |
| Órdenes | `GET` y `POST /ordenes`, `GET /ordenes/resumen`, `GET`, `PUT` y `DELETE /ordenes/{id}` | `COMPRAS_ORDENES_GESTIONAR` |
| Comprobantes y facturas | `POST /comprobantes/factura` con multipart, `GET /comprobantes`, `GET /comprobantes/{id}`, `GET /comprobantes/{id}/archivo` | `COMPRAS_COMPROBANTES_CREAR` al registrar, `COMPRAS_COMPROBANTES_VER` al consultar. La descarga acepta ambos permisos y comprueba la propiedad para un proveedor. |
| Pagos de compra | `GET` y `POST /pagos`, `GET /pagos/{id}` | `COMPRAS_PAGOS_GESTIONAR` |

### Ventas

Prefijo `/api/v1/ventas`. Las consultas del cliente se limitan a sus recursos.

| Función | Rutas relativas al prefijo | Acceso |
| --- | --- | --- |
| Catálogo | `GET /productos`, `GET /productos/{id}` | Público |
| Crear pedido y pagar | `POST /pedidos`, `POST /pagos/culqi` | `CLIENTE` |
| Consultar pedidos y pagos | `GET /pedidos`, `GET /pedidos/{id}`, `GET /pedidos/buscar`, `GET /pagos` | `CLIENTE` o `EMPLEADO` |
| Gestión de pedidos | `POST /pedidos/{id}/cancelar`, `PATCH /pedidos/{id}/estado` | `EMPLEADO` |
| Comprobantes | `POST /comprobantes`, `GET /comprobantes/{id}`, `GET /comprobantes/pedido/{pedidoId}`, `GET /pedidos/{id}/comprobante-pago`, `POST /pedidos/{id}/comprobante/enviar` | `CLIENTE` o `EMPLEADO`. El listado `GET /comprobantes` exige `EMPLEADO`. |
| Reportes | `GET /reportes/ventas-por-categoria`, `GET /reportes/productos-mas-vendidos` | `EMPLEADO` |

Los catálogos de ventas incluyen `metodos-pago`, `estados-pago`, `estados-pedido`, `tipos-comprobante` y `estados-comprobante`. Sus `GET` requieren autenticación y `PUT /{id}` exige `EMPLEADO`. El flujo completo de pedido, pago y comprobante está en la [guía de ventas](docs/ventas/README.md).

En el perfil `dev`, la documentación interactiva está en [Swagger UI](http://localhost:8080/swagger-ui.html) y el contrato se genera en [OpenAPI](http://localhost:8080/v3/api-docs).

## Requisitos

- **JDK 21**. El repositorio incluye Maven Wrapper.
- **Oracle** con una PDB abierta y un usuario con acceso al esquema de la aplicación. Oracle puede estar en la misma máquina o en un servidor.
- **Puerto 8080** libre para la API, o un puerto configurado con `SERVER_PORT`. El puerto y nombre de servicio de Oracle dependen de su instalación.
- **Node.js y npm** si también se ejecutará el frontend. Sus requisitos están en el [repositorio Angular](https://github.com/JanislyIsa/TrujillanosSAC-Frontend).

## Ejecución en desarrollo

1. **Preparar Oracle.** Sigue la [guía del esquema](database/oracle/README.md). Para un esquema vacío, prepara el usuario en la PDB y ejecuta `01_tablas.sql`, `02_catalogos.sql` y `04_verificar.sql` como propietario. Para cargar cuentas y registros de práctica, ejecuta `03_datos_demo.sql` antes de `04_verificar.sql`. [El instalador de desarrollo](database/oracle/instalar_esquema.sql) ejecuta esa secuencia con el demo incluido.
2. **Configurar la conexión.** Define `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` en la terminal o en el IDE. Para desarrollo puedes usar [application-local.properties.example](application-local.properties.example) como base de `application-local.properties` en la raíz. El archivo local está excluido de Git. Si en ese archivo ya existe una URL literal, actualízala allí o usa `SPRING_DATASOURCE_URL` para sobreescribirla en la ejecución.
3. **Iniciar el backend.** Desde la raíz en PowerShell:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   El perfil predeterminado es `dev`. En Linux o macOS el comando es `./mvnw spring-boot:run`.

4. **Comprobar el arranque.** En otra terminal, consulta el catálogo público. Una respuesta HTTP 200 con un arreglo JSON confirma que la ruta responde y puede consultar el catálogo de Oracle.

   ```powershell
   Invoke-RestMethod 'http://localhost:8080/api/v1/ventas/productos'
   ```

5. **Abrir el frontend.** En el repositorio Angular ejecuta `npm ci` y `npm start`, y abre [localhost:4200](http://localhost:4200). Angular llama a la API en `http://localhost:8080/api/v1` y el backend permite ese origen mediante CORS. Los accesos históricos de inventario redirigen a las rutas de la intranet.

Para una base existente, revisa y aplica solo las [migraciones SQL pendientes](src/main/resources/db/migration/oracle). Hibernate arranca con `ddl-auto=validate` y comprueba que el esquema exista.

## Variables de entorno

| Variable | Propósito | Ejemplo o valor por defecto |
| --- | --- | --- |
| `SPRING_PROFILES_ACTIVE` | Selecciona el perfil. | `dev` por defecto. Usar `prod` en el despliegue. |
| `DB_URL` | URL JDBC, con el puerto y servicio de Oracle. | `jdbc:oracle:thin:@//localhost:1521/FREEPDB1` |
| `DB_USERNAME`, `DB_PASSWORD` | Credenciales del esquema de Oracle. | `ELTRUJILLANO` y contraseña configurada localmente. |
| `SERVER_PORT` | Puerto HTTP del backend. | `8080` |
| `JWT_SECRET` | Clave de firmado en Base64 con al menos 32 bytes antes de codificar. Obligatoria en `prod`. | En `dev` o pruebas puede generarse al arrancar si falta. |
| `JWT_EXPIRACION_MINUTOS` | Vigencia del token. | `60` |
| `API_CORS_ORIGENES` | Orígenes permitidos, separados por comas. | `http://localhost:4200,http://localhost:4300` |
| `FRONTEND_EMPLEADOS_URL` | URL base del panel para las redirecciones a `/intranet/inventario/...`. | `http://localhost:4200` |
| `FRONTEND_URL` | URL base para enlaces incluidos en correos. | `http://localhost:4200` |
| `MAIL_HOST`, `MAIL_PORT` | Servidor SMTP. | `smtp.gmail.com`, `587` |
| `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_REMITENTE`, `MAIL_NOMBRE_REMITENTE` | Cuenta SMTP y remitente para recuperación de contraseña y comprobantes. | Configurarlos si se habilitará el envío de correos. |
| `CULQI_LLAVE_SECRETA` | Credencial del servidor para pagos en Culqi. | Configurar en el entorno para usar pagos. |
| `VENTAS_NEGOCIO_RAZON_SOCIAL`, `VENTAS_NEGOCIO_RUC`, `VENTAS_NEGOCIO_DIRECCION` | Datos del negocio que aparecen en el comprobante de pago. | Configurarlos para el entorno correspondiente. |
| `VENTAS_PEDIDO_EXPIRACION_MINUTOS` | Plazo para pagar antes de que se cancele el pedido. | `30` |
| `VENTAS_PEDIDO_EXPIRACION_HABILITADO` | Habilita la tarea que cancela los pedidos vencidos. | `true`. En pruebas de lectura se puede desactivar. |
| `APP_SEED_HABILITADO` | Inicialización de catálogos por la aplicación. | `false`. El script de datos demo carga las cuentas de prueba. |

Revisa los archivos de configuración [común](src/main/resources/application.yaml), [de desarrollo](src/main/resources/application-dev.yaml) y [de producción](src/main/resources/application-prod.yaml). Configura los valores secretos fuera del repositorio.

## Despliegue

Prepara el esquema Oracle y las variables de producción antes de iniciar el JAR. Configura `API_CORS_ORIGENES` y las URL del frontend con las direcciones del entorno de destino. Para servir tráfico externo, publica la API detrás de la configuración HTTPS del entorno. `clean package` ejecuta la suite antes de empaquetar. Consulta su [estado actual](#calidad-del-código).

```powershell
.\mvnw.cmd clean package
$env:SPRING_PROFILES_ACTIVE = 'prod'
java -jar .\target\TrujillanosSAC-0.0.1-SNAPSHOT.jar
```

En `prod`, se deshabilitan Swagger, OpenAPI y la impresión de SQL. Los registradores de SQL y parámetros de Hibernate quedan en nivel `WARN`. Después del arranque, comprueba `GET /api/v1/ventas/productos` con la URL desplegada.

**Volver a una versión anterior.** Usa el JAR de la versión anterior después de confirmar que su modelo es compatible con el esquema Oracle. Si una migración cambió ese esquema, sigue el plan de restauración o reversión definido para ese despliegue.

## Usuarios de prueba

Estas cuentas se cargan con [03_datos_demo.sql](database/oracle/03_datos_demo.sql) en un esquema de desarrollo. Usa las credenciales de prueba acordadas por el equipo.

| Usuario | Roles del demo | Uso previsto |
| --- | --- | --- |
| `admin` | `EMPLEADO` | Cargo `ADMIN`, previsto para administración, inventario y compras. |
| `almacenero` | `EMPLEADO` | Catálogo, stock, movimientos y alertas. |
| `compras` | `EMPLEADO` | Inventario, notificaciones propias, solicitudes y compras. |
| `ventas` | `EMPLEADO` | Gestión de pedidos y ventas. |
| `proveedor` | `PROVEEDOR` | Solicitudes, cotizaciones y órdenes propias. |
| `cliente` | `CLIENTE` | Tienda, pedidos y pagos propios. |

El demo incluye un almacén, cuatro productos, cuatro insumos, ocho movimientos con comprobante y una solicitud pendiente con dos líneas.

## Manejo de errores y logs

El manejador general, el filtro JWT y ventas usan los campos `timestamp`, `status`, `error`, `message`, `path` y `validationErrors`. Inventario tiene su propio formato para las excepciones del módulo con `fechaHora`, `estado`, `mensaje`, `ruta` y `errores`.

Una consulta de stock sin token devuelve un error como este.

```json
{
  "timestamp": "2026-11-24T10:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Debe iniciar sesión para acceder a este recurso",
  "path": "/api/v1/inventario/stock",
  "validationErrors": null
}
```

| Estado HTTP | Caso |
| --- | --- |
| `400` | Datos inválidos o petición mal formada. |
| `401` | Se requiere iniciar sesión o el token no es válido. |
| `403` | Falta el rol, permiso o acceso al recurso. |
| `404` | El recurso solicitado no existe. |
| `409` | Se incumple una regla de negocio, como stock insuficiente o un estado incompatible. |
| `500` | Error inesperado. Revisa la consola o el archivo de logs del backend. |

En `dev`, la aplicación puede registrar mensajes en nivel `DEBUG`. En `prod`, escribe en `logs/trujillanos-backend.log`, con rotación a 10 MB y hasta 14 archivos históricos. Las búsquedas y reportes de ventas registran sus parámetros de consulta, el número de filas y la duración. Para diagnosticar una petición, busca la hora del error y el módulo que la procesó.

## Calidad del código

### Pruebas en main

Ejecuta la suite y genera el informe JaCoCo desde la raíz del backend.

```powershell
.\mvnw.cmd clean verify
```

Maven Surefire guarda los informes en `target/surefire-reports/` y JaCoCo escribe `target/site/jacoco/jacoco.xml`. Las pruebas de integración usan H2 en memoria en modo Oracle, según la [configuración de pruebas](src/test/resources/application.properties).

| Evidencia | Resultado |
| --- | --- |
| Suite Maven, JDK 21, 26/11/2026 | **92 de 92 aprobadas** con las correcciones locales sobre `main` (`cab1624`). |
| Cobertura de líneas JaCoCo | 54,39 % en la verificación local de `main`. |
| Empaquetado del JAR | `.\mvnw.cmd clean verify` generó `TrujillanosSAC-0.0.1-SNAPSHOT.jar`. |
| Spring con Oracle, 25 y 26/11/2026 | Arranque y validación de esquema. Postman comprobó el catálogo público y la protección del stock sin JWT. La repetición con el JAR corregido devolvió 8 productos y HTTP 401 sin sesión. [Evidencia de API](docs/evidencias/verificacion-oracle-2026-11-25.md). |

Se corrigieron los cinco casos que fallaron en la corrida del 24/11/2026.

- `DatabaseProfilesTests` verifica los perfiles según las variables de conexión actuales.
- `TrujillanosSacApplicationTests` verifica el repositorio de compras por su tipo Java.
- Los datos de prueba de `VentasServiceTests` incluyen la presentación requerida por cada producto.

### Línea base de SonarQube

El informe `Equipo-LP2-E13-SonarQube.docx` registra la primera medición del **24/11/2026** con SonarQube Community Build `26.11.0.134175`. Se analizó la rama `optimizacion-yactayo`, con HEAD `485979f` y cambios locales pendientes de commit. Las cifras de la tabla corresponden a ese análisis.

| Indicador | Resultado de la línea base |
| --- | --- |
| Pruebas con Maven y JDK 24 | 92 ejecutadas, 0 fallos, 0 errores y 0 omitidas. |
| Cobertura de líneas, informe JaCoCo importado a SonarQube | 50,1 % |
| Líneas duplicadas | 0,8 % |
| Confiabilidad · Seguridad · Mantenibilidad | D · D · A |
| Incidencias | 7 en total. 4 de confiabilidad, 2 de seguridad y 1 de mantenibilidad. |
| Security hotspots | 0 detectados. |
| Quality Gate Sonar Way | OK |
| Quality Gate LP2-Curso | Pendiente de configurar y asignar. |

### Segunda medición de E13

SonarQube Community Build `26.11.0.134175` analizó el backend el **26/11/2026** en la rama local `codex/e13-quality-backend`, commit `0eb5772`. `LP2-Curso` obtuvo **OK**, con **55,4 % de cobertura de líneas**, **0,8 % de duplicación** y calificaciones **A · A · A** en confiabilidad, seguridad y mantenibilidad. En esa rama pasaron **94 de 94 pruebas Maven**.

Se documentó la aceptación de un hallazgo de CSRF en la cadena de la API stateless, que autentica con JWT en la cabecera. El [informe de la segunda medición](docs/evidencias/u3-calidad/README.md) incluye los commits, la justificación y las capturas.

## Documentación y evidencias

| Documento | Qué contiene |
| --- | --- |
| [Base de datos Oracle](database/oracle/README.md) | Creación del esquema, datos demo, migraciones y diagnóstico. |
| [Inventario](docs/inventario/README.md) | Flujos, estructura del módulo y uso del panel. |
| [Contrato de inventario](docs/inventario/openapi.json) | Especificación OpenAPI del módulo. |
| [Diseño de inventario](docs/inventario/conformidad-diagramas.md) | Correspondencia con los requisitos, clases y secuencias. |
| [Verificación de Oracle](docs/inventario/verificacion-oracle.md) | Preparación del esquema y comprobaciones SQL de la revisión del 03/11/2026. |
| [Verificación de API con Oracle](docs/evidencias/verificacion-oracle-2026-11-25.md) | Arranque de Spring, aserciones de Postman y repetición del 26/11/2026. |
| [Verificación del frontend](docs/inventario/verificacion-frontend.md) | Casos probados en navegador y capturas de la revisión del 03/11/2026. |
| [Ventas](docs/ventas/README.md) | Pedidos, pagos, comprobantes, reportes y configuración. |
| [Colaboración con Git](docs/colaboracion-git.md) | Flujo de ramas y pull requests del equipo. |
| `Equipo-LP2-E13-SonarQube.docx` | Informe entregado por el equipo con la línea base de calidad del backend y el frontend. |
| [Segunda medición E13](docs/evidencias/u3-calidad/README.md) | Quality Gate, resultados posteriores, capturas y commits de las correcciones. |

## Versiones

| Referencia | Fecha | Cambio |
| --- | --- | --- |
| `3993c5d` | 21/11/2026 | Integración de la rama de inventario en `main`. |
| `cab1624` | 22/11/2026 | Integración de ventas, JWT unificado y correos en la rama principal. |
| `0.0.1-SNAPSHOT` | Versión de desarrollo | Versión del artefacto declarada en Maven. |

`main` es la rama de integración. Los cambios de los módulos se revisan a través de pull requests.

## Autores

Los siguientes aportes se identifican en el historial de Git.

| Autor en Git | Aporte identificado |
| --- | --- |
| JanislyIsa | DTO de inventario y accesos al panel Angular. |
| Jesus Quezada | Correcciones de inventario y manejo de errores del módulo. |
| Ruben Orlando | Usuarios y empleados, portal del proveedor y compras. |
| EstebanHub07 | JWT unificado, recuperación de contraseña y comprobantes de ventas. |
