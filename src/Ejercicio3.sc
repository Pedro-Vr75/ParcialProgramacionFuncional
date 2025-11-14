def generadorSaludo(fraseBase: String): String => String = {
  def saludo(nombre: String): String = s"$fraseBase, $nombre!"
  saludo
}

val saludoF = generadorSaludo("Buenas tardes")
val saludoN = (saludoF,"Hola")