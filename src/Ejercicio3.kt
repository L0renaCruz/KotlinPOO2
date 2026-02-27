class Propina(private val consumo: Double) {
    val montoPropina: Double
        get() = when {
            consumo > 1000.0 -> consumo * 0.15
            consumo >= 500.0 -> consumo * 0.10
            else             -> consumo * 0.05
        }
    val totalFinal: Double
        get() = consumo + montoPropina
    fun mostrarRecibo() {
        println("Consumo: $$consumo")
        println("Propina sugerida: $$montoPropina")
        println("Total a pagar: $$totalFinal")
    }
}

fun main() {
    val cuenta = Propina(800.0)

    cuenta.mostrarRecibo()
}