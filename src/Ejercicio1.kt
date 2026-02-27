class Descuento(private val monto: Double) {
    fun calcularDescuento(): Double = when {
        monto >= 3000.0 -> monto * 0.20
        monto >= 1000.0 -> monto * 0.10
        else -> 0.0
    }
    fun totalAPagar(): Double = monto - calcularDescuento()
    fun mostrarResumen() {
        println("Compra: $$monto")
        println("Descuento aplicado: $$${calcularDescuento()}")
        println("Total final: $$${totalAPagar()}")
    }
}

fun main() {
    val miCompra = Descuento(3200.0)
    miCompra.mostrarResumen()
}