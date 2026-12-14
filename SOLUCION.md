## Código
Clase *Botonera* para gestionar los botones del ascensor:

```kotlin
package org.danielcastelao.dam

import org.danielcastelao.dam.Estados.*

class Botonera {
    fun nivel_0(estados: Estados) {
        when(estados) {
            is Idle -> {
                if (estados.nivel == 0) {
                    println("El ascensor ya está en Av. G. Barbón")
                }
                else if (estados.nivel == 1) {
                    estado_acual = Estados.MovingDOWN
                }
                else if (estados.nivel == 2) {
                    println("El ascensor ya está en movimiento")
                }
                else{
                    println("Error")
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> {
                println("Subiendo...")
                estado_acual = Estados.Idle(1)
            }
            Estados.MovingDOWN -> {
                println("Bajando...")
                estado_acual = Estados.Idle(0)
            }
        }
    }

    fun nivel_1(estados: Estados) {
        when(estados) {
            is Idle -> {
                if (estados.nivel == 1) {
                    println("El ascensor ya está en Plaza de Compostela")
                }
                else if (estados.nivel == 0) {
                    estado_acual = Estados.MovingUP
                }
                else if (estados.nivel == 2) {
                    println("El ascensor ya está en movimiento")
                }
                else{
                    println("Error")
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> {
                println("Subiendo...")
                estado_acual = Estados.Idle(1)
            }
            Estados.MovingDOWN -> {
                println("Bajando...")
                estado_acual = Estados.Idle(0)
            }
        }
    }
}
```

Código del *Main* para algunas pruebas extra:

```kotlin
package org.danielcastelao.dam

    fun main() {
        val botonera: Botonera = Botonera()

        botonera.nivel_0(Estados.Idle(0))
        botonera.nivel_1(Estados.Idle(0))
        
        botonera.nivel_0(Estados.Idle(1))
        botonera.nivel_1(Estados.Idle(1))

        botonera.nivel_0(Estados.Idle(2))
        botonera.nivel_1(Estados.Idle(2))
    }
```

## Resultados de tests
![img_1.png](img_1.png)
![img.png](img.png)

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