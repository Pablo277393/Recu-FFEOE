# Gestión de Empleados - Spring Boot

## Descripción
Esta aplicación es un sistema básico de gestión de empleados desarrollado con **Spring Boot**. Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Borrar) y cuenta con validaciones de datos y un conjunto completo de pruebas automatizadas.

## Tecnologías Utilizadas
- **Java 17** (Versión de compatibilidad garantizada)
- **Spring Boot 3.4.1**
- **Spring Data JPA**
- **MariaDB** (Base de datos principal)
- **H2** (Base de datos de pruebas)
- **JUnit 5** & **Mockito** (Testing)
- **Maven** (Gestión de dependencias)

## Requisitos
- JDK 17 o superior.
- Maven 3.8 o superior.
- Instancia de MariaDB ejecutándose en el puerto 3309.

## Configuración MariaDB
La aplicación está configurada para conectarse a una base de datos llamada `empresa`.
- **URL:** `jdbc:mariadb://localhost:3309/empresa`
- **Usuario:** `root`
- **Contraseña:** `root`

## Instalación y Ejecución
1. Clonar el repositorio.
2. Navegar a la carpeta del proyecto.
3. Ejecutar los siguientes comandos:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
La aplicación estará disponible en `http://localhost:8085`.

## Ejecución de pruebas
Para ejecutar la suite de pruebas unitarias y de integración:
```bash
mvn clean test
```

## Casos de Prueba
El proyecto incluye pruebas para:
- **Alta de empleados** con validación de campos (nombre, email, salario).
- **Consulta por ID**.
- **Listado general**.
- **Actualización de datos**.
- **Eliminación de registros**.

## Resultados
Actualmente, el proyecto supera satisfactoriamente todas las pruebas de integración y unitarias:
- **Build Status:** SUCCESS
- **Tests Passed:** 7

## Autor
**Pablo** - Desarrollador y Analista de Calidad.
