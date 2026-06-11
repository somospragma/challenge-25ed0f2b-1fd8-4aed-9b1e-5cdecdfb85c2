# Implementación de un sistema de procesamiento de eventos con Project Reactor

En un sistema de procesamiento de eventos de un banco, se reciben flujos de eventos desde diferentes orígenes: el motor de fraude, el buró de riesgos y el sistema de pagos. El objetivo es implementar un sistema que maneje estos flujos de manera reactiva, manteniendo la resiliencia, escalabilidad y confiabilidad. El sistema debe ser capaz de procesar eventos de forma asíncrona, manejar la consistencia de los datos y garantizar que los eventos se procesen en el orden correcto.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración del entorno de eventos

**Objetivo:** Establecer un entorno que reciba y procese eventos de múltiples orígenes.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar y definir los diferentes orígenes de eventos.
- Establecer un sistema que pueda recibir eventos de forma asíncrona desde cada origen.
- Garantizar que los eventos se procesen en el orden en que se reciben.

**Entregable:** Un sistema que reciba y procese eventos de los tres orígenes declarados, manteniendo el orden de recepción.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar la simultaneidad de eventos provenientes de diferentes fuentes.
- Piensa en la importancia de mantener la consistencia y el orden de los eventos.

</details>

### Fase 2: Manejo de la resiliencia y escalabilidad

**Objetivo:** Implementar mecanismos para garantizar la resiliencia y escalabilidad del sistema ante eventos concurrentes.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identificar posibles puntos de falla en el procesamiento de eventos.
- Implementar mecanismos de resiliencia para manejar fallos temporales y permanentes.
- Asegurar que el sistema pueda escalar para manejar un aumento en el volumen de eventos.

**Entregable:** Un sistema que maneje eventos de forma resiliente y escalable, con mecanismos para recuperarse de fallos y manejar aumentos en el volumen de eventos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de patrones de diseño reactivos para manejar la simultaneidad y la resiliencia.
- Piensa en cómo el sistema puede adaptarse dinámicamente a cambios en el volumen de eventos.

</details>

### Fase 3: Garantía de la consistencia de los datos

**Objetivo:** Implementar mecanismos para garantizar la consistencia de los datos procesados por el sistema.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identificar posibles inconsistencias en los datos procesados.
- Implementar mecanismos para garantizar la consistencia de los datos en todo momento.
- Asegurar que los eventos se procesen de forma idempotente para evitar duplicados.

**Entregable:** Un sistema que garantice la consistencia de los datos procesados, con mecanismos para evitar duplicados y manejar inconsistencias.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de claves de idempotencia para garantizar la unicidad de los eventos procesados.
- Piensa en cómo el sistema puede recuperarse de inconsistencias en los datos de forma automática.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la programación reactiva y por qué es importante en el procesamiento de eventos?
- **paraQueSirve**: ¿Para qué sirve la programación reactiva en el contexto de un sistema de procesamiento de eventos?
- **comoSeUsa**: ¿Cómo se usa Project Reactor para implementar un sistema de procesamiento de eventos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un sistema de procesamiento de eventos con programación reactiva?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño de un sistema de procesamiento de eventos reactivo?

## Criterios de Evaluacion

- Implementación de un sistema que reciba y procese eventos de múltiples orígenes manteniendo el orden de recepción.
- Implementación de mecanismos de resiliencia y escalabilidad para manejar eventos concurrentes.
- Implementación de mecanismos para garantizar la consistencia de los datos procesados.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
