## Código
Clase *Botonera* para gestionar los botones del ascensor:

```kotlin
package org.danielcastelao.dam

class Botonera {
    fun nivel_0(estados: Estados) {
        when(estados) {
            Estados.Idle -> {
                if(nivel_actual == 0) {
                    println("Ya estás en Av. G. Barbón")
                }
                else if (nivel_actual == 1) {
                    estado_acual = Estados.MovingDOWN
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> println("El ascensor llegó a Av. G. Barbón")
            Estados.MovingDOWN -> println("El ascensor ya está en movimiento")
        }
    }

    fun nivel_1(estados: Estados) {
        when(estados) {
            Estados.Idle -> {
                if(nivel_actual == 1) {
                    println("Ya estás en Plaza de Compostela")
                }
                else if (nivel_actual == 0) {
                    estado_acual = Estados.MovingUP
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> println("El ascensor ya está en movimiento")
            Estados.MovingDOWN -> println("El ascensor llegó a Plaza de Compostela")
        }
    }
}
```

## Resultado de tests
![img_1.png](img_1.png)

## Diagrama de estados con transiciones
```mermaid
stateDiagram-v2
    [*] --> Idle

    Idle --> MovingUP: nivel_0
    MovingUP --> Idle: nivel_0

    Idle --> MovingDOWN: nivel_1
    MovingDOWN --> Idle: nivel_1

    Idle --> Error: fallo
    MovingUP --> Error: fallo
    MovingDOWN --> Error: fallo
    Error --> Error: fallo


```