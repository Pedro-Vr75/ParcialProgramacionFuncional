// Ejercicio 2 le pedi que lo haga de forma mas funcional y mejorada
// Función curriﬁcada más funcional
def transformarCalificaciones(politica: Double => Double)
                             (calificaciones: List[Double]): List[Double] =
  calificaciones.map(politica)

// Políticas como funciones puras
val redondear: Double => Double = _.round
val bonificar: Double => Double = _ + 1
val disminuirAltas: Double => Double =
  n => if (n > 9) n - 0.5 else n

// Datos
val notas = List(8.3, 9.7, 7.4, 10.0)

// Aplicaciones
val resultado1 = transformarCalificaciones(redondear)(notas)
val resultado2 = transformarCalificaciones(bonificar)(notas)
val resultado3 = transformarCalificaciones(disminuirAltas)(notas)

/////Ejercicio 3, le pedi que mejorara el codigo mio ya hecho
// Generador funcional de saludos
val generadorSaludo: String => String => String =
  fraseBase => nombre => s"$fraseBase, $nombre!"

// Crear una función de saludo
val saludoF = generadorSaludo("Buenas tardes")

// Aplicar el saludo correctamente
val saludoN = saludoF("Hola")

println(saludoN)
// Buenas tardes, Hola!

