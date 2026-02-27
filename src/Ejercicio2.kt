class Evaluador {
    var calificacion: Int = 0
        set(valor) {
            field = if (valor in 0..10) valor else -1
        }
    fun resultado() = when (calificacion) {
        10          -> "Excelente"
        in 8..9     -> "Bueno"
        in 6..7     -> "Suficiente"
        in 0..5     -> "Reprobado"
        else        -> "Calificación inválida"
    }
}
fun main() {
    val examen = Evaluador()
    examen.calificacion = 9
    println("Resultado: ${examen.resultado()}")
    examen.calificacion = 4
    println("Resultado: ${examen.resultado()}")
    examen.calificacion = 15 // Prueba de error
    println("Resultado: ${examen.resultado()}") 
}