fun main() {
        println("=== BUSCAMINAS ===")
        println("Describe el tablero")
        print("Numero de filas: ")
        val filas = readln().toInt()
        print("Numero de columnas: ")
        val columnas = readln().toInt()
        print("Número de minas: ")
        val minas = readln().toInt()
        val juego = try {
            Buscaminas(filas, columnas, minas)
        } catch (e: IllegalArgumentException) {
            println("Error: ${e.message}")
            return
        }

    while (juego.getEstado() == Buscaminas.EstadoJuego.EN_CURSO) {

        imprimirTablero(juego)
        println("Acción: (d fila col) destapar | (f fila col) bandera")
        val input = readln().split(" ")

        val accion = input[0]
        val fila = input[1].toInt()
        val col = input[2].toInt()

        when (accion) {
            "d" -> juego.destapar(fila, col)
            "f" -> juego.ponerQuitarBandera(fila, col)
        }
    }

    imprimirTablero(juego)

    when (juego.getEstado()) {
        Buscaminas.EstadoJuego.GANADO -> println("Has ganado")
        Buscaminas.EstadoJuego.PERDIDO -> println("Has perdido")
        else -> {}
    }
}

fun imprimirTablero(juego: Buscaminas) {
    val tablero = juego.getTableroVisible()

    for (fila in tablero) {
        for (celda in fila) {
            print("$celda ")
        }
        println()
    }
}