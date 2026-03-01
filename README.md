🚀 PrepAssistant: AI-Powered Interview Architect
PrepAssistant es una herramienta de backend desarrollada con Spring Boot 3.4 que ayuda a candidatos a prepararse para entrevistas técnicas. Utiliza Inteligencia Artificial local (Ollama + Llama 3.2) para analizar descripciones de puestos de trabajo y generar preguntas de entrevista personalizadas y técnicamente precisas.

---

🛠️ Tecnologías y Stack
Java 21 (LTS)

Spring Boot 3.4 (Framework principal)

Spring AI (Integración con LLMs)

PostgreSQL 16 (Base de datos relacional)

Docker & Docker Compose (Gestión de infraestructura)

Ollama (Motor de inferencia de IA local)

Hibernate/JPA (Persistencia de datos)

Jakarta Validation (Integración de reglas de negocio)

---

🏗️ Arquitectura del Sistema
El proyecto sigue una arquitectura limpia dividida en capas, garantizando la escalabilidad y el mantenimiento:

Controller Layer: Endpoints REST con validación de entrada.

Service Layer: Orquestación de lógica de negocio y comunicación con el cliente de IA.

Persistence Layer: Repositorios JPA con relaciones One-to-Many (JobPosting ↔ InterviewQuestions).

AI Layer: Prompt engineering optimizado para respuestas en formato JSON.

---

🚦 Requisitos Previos
Docker Desktop (para la base de datos).

JDK 21.

Ollama instalado en el sistema.

Ejecutar: ollama pull llama3.2 para descargar el modelo.

---

🚀 Instalación y Despliegue
Clonar el repositorio:

```Bash
git clone git@github.com:davidep994/PrepAssistant.git
cd prepassistant
```

Levantar la infraestructura (Docker):

```Bash
docker-compose up -d
```

Ejecutar la aplicación:

```Bash
./mvnw spring-boot:run
```

---

🔌 API Endpoints
1. Generar Preguntas
   POST /api/v1/prep/generate

Body (JSON):

JSON
{
"roleTitle": "Junior Backend Developer",
"jobDescription": "Experiencia en Java, Spring Boot y microservicios..."
}
Response: Devuelve un JSON con el rol y 5 preguntas técnicas generadas por la IA.

2. Historial de Preparaciones
   GET /api/v1/prep/all

Response: Lista completa de todos los puestos consultados y sus preguntas almacenadas en PostgreSQL.

---

🛡️ Características Destacadas
Validación Robusta: Manejo de errores mediante @RestControllerAdvice para capturar campos vacíos o fallos en el motor de IA.

Privacidad de Datos: Al usar Ollama, ninguna descripción de trabajo o dato sensible sale de la máquina local hacia nubes externas.

Recursión Controlada: Uso estratégico de @JsonIgnore para optimizar la serialización de relaciones bidireccionales.

---

👤 Autor
Davide - Desarrollo Backend & Integración de IA - https://www.linkedin.com/in/davide-pinna94/