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

### Paso 3.1 - Medir la reduccion de condicionales

| Metrica | Antes | Ahora |
| :--- | :--- | :--- |
| **switch en clase Parrot** | 2 | **0** |
| **case por tipo de loro en Parrot** | 6 | **0** |
| **Campos solo usados por una subclase en Parrot** | 3 (numberOfCoconuts, voltage, isNailed) | **0** |
| **Clases concretas por tipo** | 0 | **3** |
| **Para anadir un cuarto loro hay que modificar** | Parrot.java (2 metodos) | **0 clases existentes** |

### Paso 3.3 - Retrospectiva del equipo

**- ¿En que momentos el navigator aporto mas valor? ¿En que momentos molesto?**
El navigator aporto mayor valor al asegurar que no se realizara ningun commit si los tests no estaban en verde. Tambien fue crucial para recordar que atributos como LOAD_FACTOR y MAX_SPEED debian ser constantes en sus respectivas subclases. No resulto molesto, ya que la comunicacion permitio mantener pasos muy pequeños y seguros.

**- ¿Hubo desacuerdos sobre el orden de los pasos? ¿Como los resolvisteis?**
No hubo desacuerdos, se siguio al pie de la letra la estrategia del surfista: crear la subclase mas sencilla (EuropeanParrot), verificarla y aplicar el mismo patron a las demas, culminando en hacer la clase padre abstracta.

**- ¿El timer de 15 minutos fue demasiado corto, demasiado largo, o adecuado?**
Fue adecuado para cada etapa, permitiendo enfocarse puramente en la refactorizacion en lugar de intentar hacer cambios enormes de una sola vez.

**- ¿Cuando exactamente "desaparecieron" los switch? ¿En que micro-paso fue?**
Desaparecieron en el Micro-paso I1, cuando la clase Parrot paso a ser abstracta y los metodos getSpeed() y getCry() se declararon abstractos delegando su implementacion polimorfica a las subclases.

**- ¿Hubo algun test que se pusiera en rojo inesperadamente? ¿Que revelo ese fallo?**
No se pusieron en rojo debido a la disciplina de los micro-pasos. Al crear primero las subclases sin cambiar el comportamiento del padre (pasos J1-J3), se aseguro que la estructura estuviera lista antes de eliminar los switch.

**- ¿Podrias anadir ahora un cuarto tipo de loro (DeadParrot) en menos de 5 minutos?**
Si, absolutamente. Solo seria necesario crear una nueva clase `DeadParrot` que herede de `Parrot` e implemente `getSpeed()` y `getCry()`. No habria que tocar ninguna clase existente, cumpliendo asi con el Principio de Abierto/Cerrado (OCP) de SOLID.
