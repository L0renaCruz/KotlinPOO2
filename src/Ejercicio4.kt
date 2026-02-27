class ValidadorEdad(val edad: Int) {
    init {
        if (edad < 0) println("Aviso: Se ha ingresado una edad negativa ($edad)")
    }
    fun categoria() = when {
        edad >= 65 -> "Adulto mayor"
        edad in 18..64 -> "Adulto"
        edad in 0..17 -> "Menor de edad"
        else -> "Edad no válida"
    }
}

fun main() {
    val usuario = ValidadorEdad(70)
    println("Resultado del análisis: ${usuario.categoria()}")
    val niño = ValidadorEdad(10)
    println("El niño es: ${niño.categoria()}")
}