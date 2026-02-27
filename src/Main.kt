//Ejercicio_1 Lampara
class Lampara{
    var ecendida: Boolean = false
    fun encender(){
        ecendida = true
    }
    fun apagar(){
        ecendida = false
    }
    fun estado(): String{
        if (ecendida == true){
            return "Encendida"
        }else{
            return "Apagando"
        }
    }
}

//Ejercicio_2 Semaforo
class Semaforo{
    var color: String = ""
    fun cambiarVerde(){
        color = "Verde"
    }
    fun cambiarAmarrillo(){
        color = "Amarrillo"
    }
    fun cambiarRojo(){
        color = "Rojo"
    }
    fun mostrarColor(): String{
        if (color == "Verde"){
            return color
        }else if(color == "Amarrillo"){
            return color
        }else{
            return color
        }
    }

}

//Ejercicio_3 Reproductor de musica
class Reprod_musica{
    var cancion: String = ""
    var reproduciendo: Boolean = true

    fun reproducir(can:String){
        reproduciendo = true
        cancion = can
    }
    fun pausar(){
        reproduciendo = false
    }
    fun estado(): String{
        if(reproduciendo == true){
            return "reproduciendo ${cancion}"
        }else{
            return "Pausado"
        }
    }
}

//Ejercicio_4 Termometro
class Termonetro{
    var temperatura: Double = 0.0

    fun subir(grados: Double){
        temperatura += grados
    }

    fun bajar(grados: Double){
        temperatura -= grados
    }
    fun mostrarTemp(){
        println(temperatura)
    }
}

//Ejercico_5 Puerta
class Puerta{
    var puert: Boolean=true
    fun abrir(){
        puert = true
    }
    fun cerrar(){
        puert = false
    }
    fun estado(): String{
        if(puert == true){
            return "Abierta"
        }else{
            return "Cerrado"
        }

    }
}

fun main(){
    /*val lampara = Lampara()
    println(lampara.estado())
    lampara.encender()
    println(lampara.estado())
    lampara.apagar()
    println(lampara.estado())
    */

    /*val semaforo = Semaforo()
    semaforo.cambiarVerde()
    println(semaforo.mostrarColor())
    semaforo.cambiarAmarrillo()
    println(semaforo.mostrarColor())
    */

    /*val reprodMusical = Reprod_musica()
    reprodMusical.reproducir("kiss")
    println(reprodMusical.estado())
    reprodMusical.pausar()
    println(reprodMusical.estado())
    */

    /*val t = Termonetro()
    t.subir(5.0)
    t.bajar(2.0)
    t.mostrarTemp()
    */
    val puert = Puerta()
    puert.abrir()
    println(puert.estado())

}




