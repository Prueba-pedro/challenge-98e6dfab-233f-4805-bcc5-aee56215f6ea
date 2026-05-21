# Aplicación de Patrones GRASP en un Sistema Backend

Necesitamos fortalecer la comprensión y aplicación práctica de patrones GRASP en el diseño de un sistema backend. El objetivo es aplicar al menos dos patrones como Experto en Información, Creador, Controlador, Alta Cohesión y Bajo Acoplamiento para mejorar la estructura y el mantenimiento del sistema.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Patrones GRASP |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Exploración del Dominio

**Objetivo:** Comprender las reglas de negocio y los requisitos del sistema.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica las reglas de negocio clave del sistema.
- Determina los componentes principales y sus responsabilidades.

**Entregable:** Mapa conceptual del sistema con los componentes y sus responsabilidades.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el Experto en Información debe encargarse de los datos y la lógica relacionada.
- El Creador debe ser responsable de la creación de objetos.

</details>

### Fase 2: Aplicación de Patrones GRASP

**Objetivo:** Aplicar al menos dos patrones GRASP en el diseño del sistema.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Selecciona al menos dos patrones GRASP para aplicar en el diseño del sistema.
- Diseña la estructura del sistema aplicando los patrones seleccionados.

**Entregable:** Diagrama de clases que muestra la aplicación de los patrones GRASP.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el Controlador debe manejar la lógica de control y coordinación.
- El Alta Cohesión y Bajo Acoplamiento deben guiar la estructura de tus clases.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es el patrón Experto en Información y cómo se aplica en el sistema?
- **paraQueSirve**: ¿Para qué sirve el patrón Creador en el diseño del sistema?
- **comoSeUsa**: ¿Cómo se usa el patrón Controlador para manejar la lógica de control y coordinación?
- **erroresComunes**: ¿Cuáles son los errores comunes al aplicar el patrón Alta Cohesión y Bajo Acoplamiento?
- **queDecisionesImplica**: ¿Qué decisiones implica la aplicación de los patrones GRASP en el diseño del sistema?

## Criterios de Evaluacion

- Identificar las reglas de negocio y componentes del sistema.
- Seleccionar y aplicar al menos dos patrones GRASP en el diseño.
- Crear un diagrama de clases que muestre la aplicación de los patrones.
- Justificar las decisiones tomadas al aplicar los patrones.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
