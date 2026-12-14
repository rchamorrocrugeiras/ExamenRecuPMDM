# Solución: Máquina de estados del Halo de Vigo

## 1. Objetivo

El objetivo es implementar una máquina de estados que controle
el movimiento del mecanismo entre el nivel 0 y el nivel 1.

## 2. Estados

La máquina tiene cuatro estados:

- `Idle`: el mecanismo está parado en un nivel.
- `MovingUP`: el mecanismo está subiendo.
- `MovingDOWN`: el mecanismo está bajando.
- `Error`: se ha producido un error y no puede moverse.

## 3. Variables

* `nivel_actual` (`Int`): Almacena el nivel en el que se encuentra el ascensor (`0`: Av. García Barbón, `1`: Pza. Compostela, `2`: En movimiento, `-1`: Error). Iniciado dn `0`
* `estado_actual` (`Estados`): Controla el estado de la máquina en ese momento(`Idle`, `MovingUP`, `MovingDOWN`, `Error`)
* `nivel_destino` (`Int`): Indica el nivel/planta al que se quiere ir
* `fallo` (`Boolean`): Indicador de si se ha producido un error en el sistema
* `nivel_0` (`Boolean`): Boton del ascensor para seleccionar la nivel/planta 0
* `nivel_1` (`Boolean`): Boton del ascensor para seleccionar la nivel/planta 1

## 4. Transiciones

- Desde `Idle` en el nivel 0, al pulsar `nivel_1`,
  se pasa a `MovingUP`.
- Desde `Idle` en el nivel 1, al pulsar `nivel_0`,
  se pasa a `MovingDOWN`.
- Al finalizar una subida o bajada, se llega al nivel
  de destino y se vuelve a `Idle`.
- Si se activa un error, se pasa a `Error`.
- En `Error`, los botones no permiten mover el mecanismo.

## 5. Diagrama de estados

```mermaid
stateDiagram-v2
    [*] --> Idle

    Idle --> MovingUP: nivel_actual == 0 && (nivel_1 || nivel_destino == 1)
    MovingUP --> Idle: llegada a nivel 1 (nivel_actual = 1)

    Idle --> MovingDOWN: nivel_actual == 1 && (nivel_0 || nivel_destino == 0)
    MovingDOWN --> Idle: llegada a nivel 0 (nivel_actual = 0)

    Idle --> Error: fallo == true
    MovingUP --> Error: fallo == true
    MovingDOWN --> Error: fallo == true
    Error --> Error: fallo == true
```

## 6. Pruebas

Los tests comprueban:

- Los valores de nivel para cada estado.
- Las transiciones de subida y bajada.
- La llegada a ambos niveles.
- El comportamiento de los botones en cada nivel.
- El bloqueo del mecanismo en caso de error.

## 7. Funcionamiento

* `gestor()`: Actua como el centro de la maquina de estados, evalua el `estado_actual` mediante un bloque `when` y dirige la ejecución, devolviendo el `nivel_actual` actualizado
* `gestionarIdle()`: Comprueba si existe error (`fallo`) o si se ha pulsado algún boton del ascensor (`nivel_0`, `nivel_1`) para inciar los estados de movimiento (`MovingUP` o `MovingDOWN`)
* `gestionarMovingUp()`: Simula el ascenso estableciendo y completando la llegada al nivel `1` bajo el estado `Idle`
* `gestionarMovingDown()`: Simula el descenso estableciendo y completando la llegada al nivel `0` bajo el estado `Idle`
* `gestionarError()`: Bloquea de el sistema, estableciendo el estado en `Error` y el nivel actual a `-1`

## 8. Comprobación del funcionamiento de los Test

![ComprobacionTests.png](capturas/ComprobacionTests.png)