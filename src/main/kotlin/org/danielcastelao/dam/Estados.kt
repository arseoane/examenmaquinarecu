package org.danielcastelao.dam

sealed class Estados {
    data class Idle(var nivel: Int) : Estados()
    object MovingUP : Estados()
    object MovingDOWN : Estados()
    object Error : Estados()
}