# SERF - Sistema Empresarial de Reportes Financieros

## Descripción General
SERF es una aplicación web diseñada para automatizar la consolidación de reportes financieros en empresas multinacionales como FinanCorp S.A., que manejan datos de ventas y stock desde múltiples filiales. El sistema integra información, genera reportes estandarizados y facilita la toma de decisiones estratégicas en tiempo real.

---

## Arquitectura
El proyecto sigue una arquitectura de tres capas:
1. Capa de Datos: adaptadores que unifican distintas fuentes de información.
2. Capa de Negocio: lógica de generación de reportes (uso de patrones de diseño).
3. Capa de Presentación: API REST con Spring Boot que permite generar reportes vía navegador.

---

 ## Patrones de Diseño Utilizados
- Adapter: estandariza datos de entrada (CSV, JSON, XML).
- Builder:construye reportes paso a paso (cabecera, secciones, totales).
- Factory: selecciona el tipo de reporte a generar.
- Composite: permite estructurar el reporte en secciones jerárquicas.
- Prototype: reutiliza plantillas de reportes.
- Facade: centraliza la generación de reportes (servicio principal).

---

##  Requisitos Técnicos
- Java 17
- Maven 3.9
- Spring Boot 3.3.2

---

##  Ejecución del Proyecto
1. Clonar o descargar este repositorio.  
2. Abrir consola en la carpeta raíz del proyecto (`serf_project`).
3. Ejecutar:
   ``bash
   mvn clean install
   mvn spring-boot:run
