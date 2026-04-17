# 🚀 Sistema de Monitoreo con Proxy Pattern

Este proyecto es una implementación del **Patrón Proxy** estructural para el monitoreo y auditoría de microservicios (Inventario, Pedidos y Pagos). Desarrollado para la materia de **Patrones de Software** de la Universidad Cooperativa de Colombia.

## 🛠️ Tecnologías Usadas
- **Java 17** (LTS)
- **Spring Boot 3.2.4**
- **Maven** (Gestor de dependencias)
- **Lombok** (Para reducir código repetitivo)

## 🏗️ Estructura del Patrón Proxy
En este proyecto, el patrón Proxy se utiliza para interceptar llamadas a los servicios reales:
1.  **Interfaz (`MicroserviceProxy<T>`)**: Define el contrato común para el Proxy y los Servicios Reales.
2.  **Servicios Reales (`InventoryServiceImpl`, etc.)**: Contienen la lógica de negocio "pesada".
3.  **Proxy (`LoggingProxy`)**: Actúa como intermediario. Antes de llamar al servicio real, inicia un cronómetro; después de la llamada, calcula la duración, registra el estado (ÉXITO/ERROR) y guarda el log en el sistema de métricas.

## 💻 Ejecución Local

### Requisitos
- Tener instalado **Java 17** o superior.
- Tener **Maven** instalado (o usar las herramientas de Java en VS Code).

### Pasos
1. Abre esta carpeta en **VS Code**.
2. Si tienes el "Extension Pack for Java", simplemente dale a **Run** en la clase `MonitoringApplication.java`.
3. Alternativamente, usa la terminal:
   ```bash
   mvn spring-boot:run
   ```
4. El backend estará disponible en: `http://localhost:8080`

## 🛤️ Despliegue en Railway

Este código está preparado para conectarse a **Railway** automáticamente:
1. Sube este código a un repositorio de **GitHub**.
2. En Railway, crea un **New Project** -> **Deploy from GitHub repo**.
3. Selecciona este repositorio.
4. Railway detectará el `pom.xml` y desplegará la aplicación usando la variable de entorno `PORT`.

## 📡 Endpoints Principales

### Servicios (Pasan por el Proxy)
- `POST /api/services/inventory/{operation}`
- `POST /api/services/orders/{operation}`
- `POST /api/services/payments/{operation}`
  *Nota: El servicio de pagos tiene un 10% de probabilidad de fallo intencional.*

### Métricas
- `GET /api/metrics/summary`: Resumen de llamadas, tasa de error y tiempos promedio.
- `GET /api/metrics/logs`: Historial detallado de logs (soporta filtros por servicio y estado).
- `POST /api/metrics/simulate-load`: Genera 50 llamadas aleatorias para probar el dashboard.

---
**Desarrollado por:** Tutor AI (Antigravity) para Estudiante de Ingeniería de Software UCC.
