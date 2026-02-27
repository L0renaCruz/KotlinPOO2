class Comparador(private val n1: Int, private val n2: Int) {
    fun comparar(): String = when {
        n1 > n2  -> "$n1 es el mayor"
        n2 > n1  -> "$n2 es el mayor"
        else     -> "Ambos son iguales ($n1)"
    }
}

fun main() {
    val comp = Comparador(15, 8)
    println(comp.comparar())
    val compIgual = Comparador(10, 10)
    println(compIgual.comparar())
}