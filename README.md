# 🏢 API de Gestión de Pólizas - Prueba técnica

**Prueba Técnica - Desarrollador TI Senior**

Sistema de gestión de pólizas de arrendamiento (Individuales y Colectivas).

---

## 📋 Índice

1. [Requisitos Previos](#-requisitos-previos)
2. [Cómo Obtener el Proyecto](#-cómo-obtener-el-proyecto)
3. [Configuración del Entorno](#-configuración-del-entorno)
4. [Ejecución Paso a Paso](#-ejecución-paso-a-paso)
5. [Verificación del Funcionamiento](#-verificación-del-funcionamiento)
6. [Catálogo de Endpoints](#-catálogo-de-endpoints)
7. [Pruebas con curl](#-pruebas-con-curl)
8. [Pruebas con Postman](#-pruebas-con-postman)
9. [Base de Datos H2](#-base-de-datos-h2)
10. [Estructura del Proyecto](#-estructura-del-proyecto)
11. [Decisiones Técnicas](#-decisiones-técnicas)
12. [Solución de Problemas](#-solución-de-problemas)

---

## 🔧 Requisitos Previos

### Software Necesario

| Herramienta | Versión Mínima | ¿Cómo verificar? | ¿Dónde descargar? |
|-------------|----------------|------------------|-------------------|
| **Java JDK** | 17 o superior | `java -version` | [Adoptium](https://adoptium.net/) o [Oracle](https://www.oracle.com/java/technologies/downloads/) |
| **Git** | 2.0+ | `git --version` | [Git SCM](https://git-scm.com/downloads) |

> **Nota**: El proyecto incluye Maven Wrapper (`./mvnw`), por lo que **NO requiere instalar Maven**. Se descarga automáticamente la primera vez.

### Verificación Rápida en Linux / Mac

```bash
# Verificar Java
java -version
# Debe mostrar: openjdk version "17.x.x" o superior

# Verificar Git
git --version
# Debe mostrar: git version 2.x.x o superior
```

### Verificación Rápida en Windows (PowerShell)

```powershell
# Verificar Java
java -version

# Verificar Git
git --version
```

> ⚠️ **Importante**: Si alguno de estos comandos no funciona, instale la herramienta correspondiente antes de continuar.

---

## 📥 Cómo Obtener el Proyecto

### Opción 1: Desde el archivo ZIP

1. Extraiga el archivo `NombreApellido_Prueba_Tecnica.zip`
2. Obtendrá una carpeta llamada `polizas-seguros-bolivar`
3. Abra esa carpeta en su terminal o IDE

### Opción 2: Clonar desde Git

```bash
git clone <url-del-repositorio>
cd polizas-seguros-bolivar
```

---

## ⚙️ Configuración del Entorno

### Configuración Automática (No requiere cambios)

El proyecto funciona **sin configuración adicional** porque:

- Usa **H2 en memoria** (no necesita instalar PostgreSQL, MySQL, ni ningún otro motor de base de datos)
- La **API Key** ya está configurada como `123456`
- El **IPC** está configurado en `0.8%`
- Los **datos de prueba** se crean automáticamente al iniciar la aplicación

### Configuración Opcional (Solo si necesita cambiar algo)

Si desea modificar la API Key o el porcentaje de IPC, edite `src/main/resources/application.yml`:

```yaml
app:
  seguridad:
    api-key: 123456        # Cambiar si desea otra API Key
  ipc:
    porcentaje: 0.8        # Cambiar porcentaje de IPC
```

---

## 🚀 Ejecución Paso a Paso

### Opción A: Con IntelliJ IDEA (Cualquier Sistema Operativo)

#### Paso 1: Abrir el Proyecto

```
1. Abra IntelliJ IDEA
2. Menú: File → Open
3. Navegue hasta la carpeta polizas-seguros-bolivar
4. Seleccione la carpeta y haga clic en "OK"
5. Espere a que IntelliJ indexe el proyecto (puede tomar 1 o 2 minutos)
6. Si aparece un popup "Maven build scripts found", haga clic en "Load"
```

#### Paso 2: Configurar JDK (si es necesario)

```
1. Menú: File → Project Structure → Project
2. En "SDK", seleccione Java 17 (o superior)
3. Si no aparece, haga clic en "Add SDK" → "Download JDK"
4. Seleccione versión 17 y proveedor "Eclipse Temurin"
5. Haga clic en "Apply" y luego en "OK"
```

#### Paso 3: Ejecutar la Aplicación

```
1. En el panel izquierdo, expanda:
   src → main → java → com.segurosbolivar.polizas
2. Haga clic derecho en PolizasApplication.java
3. Seleccione "Run 'PolizasApplication'"
4. O use el botón verde ▶️ en la barra superior
```

#### Paso 4: Verificar que Funciona

En la consola de IntelliJ, debe ver algo como:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot :: (v3.3.0)

 INFO ... PolizasApplication : Started PolizasApplication in 3.456 seconds
 INFO ... DataInitializer      : Datos de prueba listos:
 INFO ... DataInitializer      : Póliza Individual ID: 1 (1 riesgo)
 INFO ... DataInitializer      : Póliza Colectiva ID: 2 (2 riesgos)
```

---

### Opción B: Con Terminal (Linux / Mac)

#### Paso 1: Navegar a la carpeta del proyecto

```bash
cd polizas-seguros-bolivar
```

#### Paso 2: Dar permisos de ejecución al Maven Wrapper

```bash
chmod +x mvnw
```

#### Paso 3: Compilar y ejecutar

```bash
./mvnw spring-boot:run
```

La primera vez que ejecute este comando, Maven descargará automáticamente todas las dependencias necesarias. Esto puede tomar entre 2 y 5 minutos dependiendo de su conexión a internet. Ejecuciones posteriores serán mucho más rápidas.

#### Paso 4: Verificar que funciona

Debe ver en la terminal el mismo log de Spring Boot iniciando que se mostró anteriormente.

---

### Opción C: Con Terminal (Windows)

#### Paso 1: Navegar a la carpeta del proyecto

```cmd
cd polizas-seguros-bolivar
```

#### Paso 2: Compilar y ejecutar

```cmd
mvnw.cmd spring-boot:run
```

La primera vez que ejecute este comando, Maven descargará automáticamente todas las dependencias necesarias. Esto puede tomar entre 2 y 5 minutos dependiendo de su conexión a internet.

#### Paso 3: Verificar que funciona

Debe ver en la terminal el mismo log de Spring Boot iniciando que se mostró anteriormente.

---

### Opción D: Con Visual Studio Code

```
1. Instale las extensiones:
   - Extension Pack for Java
   - Spring Boot Extension Pack
2. Abra la carpeta del proyecto en VS Code
3. Navegue a PolizasApplication.java
4. Haga clic en "Run" que aparece sobre el método main
```

---

## ✅ Verificación del Funcionamiento

### Prueba Rápida de Salud

Abra su navegador y visite:

```
http://localhost:8080/actuator/health
```

Debe ver:

```json
{"status":"UP"}
```

### Consola H2 (Base de Datos)

Abra su navegador y visite:

```
http://localhost:8080/h2-console
```

En la pantalla de login, ingrese los siguientes datos:

| Campo | Valor |
|-------|-------|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:mem:polizasdb |
| User Name | sa |
| Password | *(dejar vacío)* |

Haga clic en **"Connect"** y podrá ver las tablas `POLIZAS` y `RIESGOS` con datos de prueba precargados.

### Swagger UI (Documentación Interactiva)

Abra su navegador y visite:

```
http://localhost:8080/swagger-ui/index.html
```

Aquí puede probar todos los endpoints directamente desde el navegador.

**Importante**: Debe configurar el header de seguridad en Swagger:

1. Haga clic en el botón **"Authorize"** 🔒 (ubicado en la parte superior derecha)
2. Ingrese el valor: `123456`
3. Haga clic en **"Authorize"**
4. Cierre el popup

A partir de ese momento, todas las peticiones desde Swagger incluirán automáticamente el header `x-api-key: 123456`.

---

## 📚 Catálogo de Endpoints

### 🔹 Pólizas

| Método | Endpoint | Descripción | Códigos de Respuesta |
|--------|----------|-------------|---------------------|
| `GET` | `/api/v1/polizas` | Listar todas las pólizas | 200 OK |
| `GET` | `/api/v1/polizas?tipo=INDIVIDUAL` | Filtrar por tipo | 200 OK |
| `GET` | `/api/v1/polizas?estado=VIGENTE` | Filtrar por estado | 200 OK |
| `GET` | `/api/v1/polizas?tipo=COLECTIVA&estado=VIGENTE` | Filtrar por tipo y estado | 200 OK |
| `GET` | `/api/v1/polizas/{id}/riesgos` | Ver riesgos de una póliza | 200 OK / 404 Not Found |
| `POST` | `/api/v1/polizas/{id}/renovar` | Renovar póliza (+IPC) | 200 OK / 404 Not Found / 409 Conflict |
| `POST` | `/api/v1/polizas/{id}/cancelar` | Cancelar póliza y todos sus riesgos | 200 OK / 404 Not Found / 409 Conflict |
| `POST` | `/api/v1/polizas/{id}/riesgos` | Agregar riesgo a póliza | 201 Created / 400 Bad Request / 404 Not Found / 409 Conflict |

### 🔹 Riesgos

| Método | Endpoint | Descripción | Códigos de Respuesta |
|--------|----------|-------------|---------------------|
| `POST` | `/api/v1/riesgos/{id}/cancelar` | Cancelar riesgo individual | 200 OK / 404 Not Found / 409 Conflict |

### 🔹 CORE Mock (Simulador del sistema legado)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/v1/core-mock/evento` | Simula recepción de eventos del CORE transaccional legado |


---

## 📮 Pruebas con Postman

### Configuración Inicial

1. Abra Postman
2. Cree una nueva colección llamada **"Seguros Bolívar - Pólizas"**
3. Configure una variable de colección:
    - Nombre: `base_url`
    - Valor inicial: `http://localhost:8080`
    - Valor actual: `http://localhost:8080`

### Configurar Header Global de Seguridad

En la colección, vaya a la pestaña **"Pre-request Script"** y agregue:

```javascript
// No es necesario script, configurar en Headers de la colección:
```

En su lugar, vaya a la pestaña **"Headers"** de la colección y agregue:

| Header | Value |
|--------|-------|
| `x-api-key` | `123456` |

Esto aplicará automáticamente el header a todas las peticiones dentro de la colección.

### Requests para Crear

#### Request 1: Listar Todas las Pólizas

```
Name: Listar Pólizas
Method: GET
URL: {{base_url}}/api/v1/polizas
```

#### Request 2: Filtrar Pólizas por Tipo

```
Name: Filtrar por Tipo
Method: GET
URL: {{base_url}}/api/v1/polizas?tipo=INDIVIDUAL
```

#### Request 3: Ver Riesgos de Póliza

```
Name: Ver Riesgos
Method: GET
URL: {{base_url}}/api/v1/polizas/2/riesgos
```

#### Request 4: Agregar Riesgo a Colectiva

```
Name: Agregar Riesgo
Method: POST
URL: {{base_url}}/api/v1/polizas/2/riesgos
Body: raw → JSON
```

```json
{
  "direccionInmueble": "Calle 80 #15-20, Bogotá",
  "nombreArrendatario": "Luis García",
  "documentoArrendatario": "77788899",
  "arrendadorNombre": "Diana Torres",
  "arrendadorDocumento": "99888777",
  "valorCanonAsignado": 2500000,
  "fechaInicioCobertura": "2026-07-01"
}
```

#### Request 5: Renovar Póliza

```
Name: Renovar Póliza
Method: POST
URL: {{base_url}}/api/v1/polizas/1/renovar
```

#### Request 6: Cancelar Riesgo

```
Name: Cancelar Riesgo
Method: POST
URL: {{base_url}}/api/v1/riesgos/1/cancelar
```

#### Request 7: Cancelar Póliza

```
Name: Cancelar Póliza
Method: POST
URL: {{base_url}}/api/v1/polizas/1/cancelar
```

#### Request 8: Probar CORE Mock

```
Name: CORE Mock
Method: POST
URL: {{base_url}}/api/v1/core-mock/evento
Body: raw → JSON
```

```json
{
  "evento": "ACTUALIZACION",
  "polizaId": 555
}
```

---

## 🗄️ Base de Datos H2

### Acceso a la Consola

```
URL: http://localhost:8080/h2-console
```

### Datos de Conexión

| Campo | Valor |
|-------|-------|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:mem:polizasdb |
| User Name | sa |
| Password | *(dejar vacío)* |

### Tablas Disponibles

- **POLIZAS**: Pólizas de arrendamiento
- **RIESGOS**: Riesgos asociados a cada póliza

### Consultas SQL Útiles

Puede ejecutar estas consultas directamente en la consola H2:

```sql
-- Ver todas las pólizas con sus datos
SELECT * FROM POLIZAS;

-- Ver todos los riesgos con sus datos
SELECT * FROM RIESGOS;

-- Ver riesgos de una póliza específica
SELECT * FROM RIESGOS WHERE Id_Poliza = 2;

-- Contar riesgos activos por cada póliza
SELECT 
    p.Id_Poliza,
    p.tipo,
    p.estado,
    COUNT(r.Id_Riesgo) as total_riesgos_activos
FROM POLIZAS p
LEFT JOIN RIESGOS r ON p.Id_Poliza = r.Id_Poliza AND r.estado = 'ACTIVO'
GROUP BY p.Id_Poliza, p.tipo, p.estado;

-- Ver pólizas con su cantidad de riesgos (activos y cancelados)
SELECT 
    p.Id_Poliza,
    p.tipo,
    p.tomador_nombre,
    COUNT(r.Id_Riesgo) as total_riesgos,
    SUM(CASE WHEN r.estado = 'ACTIVO' THEN 1 ELSE 0 END) as riesgos_activos,
    SUM(CASE WHEN r.estado = 'CANCELADO' THEN 1 ELSE 0 END) as riesgos_cancelados
FROM POLIZAS p
LEFT JOIN RIESGOS r ON p.Id_Poliza = r.Id_Poliza
GROUP BY p.Id_Poliza, p.tipo, p.tomador_nombre;
```

### ⚠️ Notas Importantes sobre H2

- La base de datos es **EN MEMORIA**
- Los datos se **PIERDEN** completamente al reiniciar la aplicación
- Los datos de prueba se **RECREAN automáticamente** cada vez que inicia la aplicación
- **No se requiere instalar** ningún motor de base de datos adicional
- En un entorno de producción se recomienda migrar a PostgreSQL

---

## 📁 Estructura del Proyecto

```
polizas-seguros-bolivar/
│
├── .gitignore                              # Archivos excluidos de Git
├── pom.xml                                 # Configuración de Maven y dependencias
├── README.md                               # Este archivo de documentación
├── mvnw                                    # Maven Wrapper para Linux/Mac
├── mvnw.cmd                                # Maven Wrapper para Windows
│
├── .mvn/
│   └── wrapper/
│       ├── maven-wrapper.jar               # JAR del wrapper de Maven
│       └── maven-wrapper.properties        # Propiedades del wrapper
│
└── src/
    ├── main/
    │   ├── java/com/segurosbolivar/polizas/
    │   │   │
    │   │   ├── PolizasApplication.java           # Clase principal con @SpringBootApplication
    │   │   │
    │   │   ├── domain/                            # CAPA DE DOMINIO (Núcleo del negocio)
    │   │   │   ├── model/                         # Entidades JPA y Enums
    │   │   │   │   ├── Poliza.java               # Entidad: Póliza de arrendamiento
    │   │   │   │   ├── Riesgo.java               # Entidad: Riesgo asegurado
    │   │   │   │   ├── TipoPoliza.java           # Enum: INDIVIDUAL, COLECTIVA
    │   │   │   │   ├── EstadoPoliza.java         # Enum: VIGENTE, RENOVADA, CANCELADA
    │   │   │   │   └── EstadoRiesgo.java         # Enum: ACTIVO, CANCELADO
    │   │   │   ├── service/                       # Servicios de dominio (lógica pura)
    │   │   │   │   └── RenovacionDomainService.java  # Cálculo de renovación con IPC
    │   │   │   └── exception/                     # Excepciones de negocio
    │   │   │       ├── ReglaNegocioException.java
    │   │   │       ├── RecursoNoEncontradoException.java
    │   │   │       └── ConflictoNegocioException.java
    │   │   │
    │   │   ├── application/                       # CAPA DE APLICACIÓN (Casos de uso)
    │   │   │   ├── dto/                           # Objetos de transferencia de datos
    │   │   │   │   ├── request/
    │   │   │   │   │   └── RiesgoRequest.java     # Request para crear riesgo
    │   │   │   │   └── response/
    │   │   │   │       ├── PolizaResponse.java    # Response de póliza
    │   │   │   │       ├── RiesgoResponse.java    # Response de riesgo
    │   │   │   │       └── ErrorResponse.java     # Response de error estructurado
    │   │   │   ├── service/                       # Servicios de aplicación (orquestación)
    │   │   │   │   ├── PolizaApplicationService.java      # Casos de uso de pólizas
    │   │   │   │   ├── RiesgoApplicationService.java     # Casos de uso de riesgos
    │   │   │   │   ├── CoreIntegrationService.java       # Integración con CORE legado
    │   │   │   │   └── NotificacionService.java          # Notificaciones asíncronas
    │   │   │   └── port/                          # Puertos (interfaces de repositorio)
    │   │   │       ├── PolizaRepository.java      # Repositorio JPA de pólizas
    │   │   │       └── RiesgoRepository.java      # Repositorio JPA de riesgos
    │   │   │
    │   │   ├── infrastructure/                    # CAPA DE INFRAESTRUCTURA
    │   │   │   ├── config/                        # Configuraciones y filtros
    │   │   │   │   ├── ApiKeyFilter.java          # Filtro de validación API Key
    │   │   │   │   └── DataInitializer.java       # Inicializador de datos de prueba
    │   │   │   └── exception/
    │   │   │       └── GlobalExceptionHandler.java # Manejador global de excepciones
    │   │   │
    │   │   └── interface/                         # CAPA DE INTERFAZ (REST API)
    │   │       └── rest/
    │   │           ├── PolizaController.java      # Endpoints REST de pólizas
    │   │           ├── RiesgoController.java      # Endpoints REST de riesgos
    │   │           └── CoreMockController.java    # Mock del CORE transaccional
    │   │
    │   └── resources/
    │       └── application.yml                    # Configuración de la aplicación
    │
    └── test/
        └── java/com/segurosbolivar/polizas/       # Pruebas unitarias
```

---

**© 2026 - Prueba Técnica Seguros Bolívar - Desarrollador TI Senior**