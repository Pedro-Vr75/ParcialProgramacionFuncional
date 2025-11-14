def transformarCalificaciones(calificaciones: List[Double], politica: Double => Double ): List[Double] = {
  calificaciones.map(politica)
}
def redondear(nota: Double): Double = nota.round
def bonificar(nota: Double): Double = nota + 1
def disminuirAltas(nota: Double): Double =
  if (nota > 9) nota - 0.5 else nota

val notas = List(8.3, 9.7, 7.4, 10.0)
val resultado1 = transformarCalificaciones(notas, redondear)
val resultado2 = transformarCalificaciones(notas, bonificar)
val resultado3 = transformarCalificaciones(notas, disminuirAltas)