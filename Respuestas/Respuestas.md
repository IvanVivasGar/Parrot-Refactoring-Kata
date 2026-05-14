# Respuestas: Parrot Refactoring Kata

## Modulo 1: Analisis del Codigo y Entorno

### Paso 1.2: Los tests ya estan escritos
- ¿Cuantos escenarios cubre la suite para cada tipo de loro?
  - European: 1 escenario para getSpeed y 1 para getCry.
  - African: 3 escenarios para getSpeed (1 coco, 2 cocos, 0 cocos) y 1 para getCry.
  - Norwegian Blue: 3 escenarios para getSpeed (clavado, no clavado, no clavado con alto voltaje) y 2 para getCry (alto voltaje, sin voltaje).
- ¿Que valores concretos se testean para getSpeed() y getCry()?
  - getSpeed(): 12.0 (European), 3.0, 0.0, 12.0 (African), 0.0, 18.0, 24.0 (Norwegian Blue).
  - getCry(): "Sqoork!" (European), "Sqaark!" (African), "Bzzzzzz", "..." (Norwegian Blue).
- ¿Hay tests de casos limite (loro Noruego clavado, loro Africano con 0 cocos)?
  - Si, se testea el loro Noruego clavado (`getSpeedNorwegianBlueParrot_nailed`), y el loro Africano con 0 cocos (`getSpeedOfAfricanParrot_With_No_Coconuts`).

### Ficha de Analisis - Paso 1.3

**1. CODE SMELLS DETECTADOS:**
- [x] Switch Statement / Conditional by Type
- [x] Campos en la clase base que solo usa una subclase
- [x] Enum que modela tipos de objetos (senal de que deberia haber subclases)
- [ ] "Unreachable" exception como muleta del switch

**2. ATRIBUTOS POR TIPO DE LORO:**

| TIPO | Usa numberOfCoconuts | Usa voltage | Usa isNailed |
| :--- | :--- | :--- | :--- |
| **EUROPEAN** | No | No | No |
| **AFRICAN** | Si | No | No |
| **NORWEGIAN_BLUE** | No | Si | Si |

**3. COMPORTAMIENTO DE getSpeed() POR TIPO:**
- **EUROPEAN:** speed = 12.0 (getBaseSpeed)
- **AFRICAN:** speed = Math.max(0, 12.0 - 9.0 * numberOfCoconuts)
- **NORWEGIAN_BLUE:** speed = 0 (si nailed) / Math.min(24.0, voltage * 12.0) (si libre)

**4. COMPORTAMIENTO DE getCry() POR TIPO:**
- **EUROPEAN:** cry = "Sqoork!"
- **AFRICAN:** cry = "Sqaark!"
- **NORWEGIAN_BLUE:** cry = "Bzzzzzz" (si voltage > 0) / "..." (si no)

**5. PREGUNTA DE ORO:** 
¿Que pasa con numberOfCoconuts, voltage e isNailed cuando los mueves a las subclases que los necesitan? ¿Pueden eliminarse del constructor de la clase base?
- Pasan a ser atributos exclusivos de cada subclase. Al hacerlo, pueden eliminarse completamente de la clase base y de su constructor. Esto simplifica enormemente el diseno ya que cada clase solo contiene los datos que necesita para operar, cumpliendo el principio de responsabilidad unica.

## Modulo 3: Metricas de Exito y Retrospectiva
(Se completara despues de la refactorizacion)
