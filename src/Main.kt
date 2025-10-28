import model.Consulta
import model.Dueno
import model.Mascota

fun main() {
    println("Registro de nueva mascota ")

    print("Nombre de la mascota: ")
    val nombreMascota = readlnOrNull() ?: "Sin nombre"

    print("Especie (Perro, Gato, etc.): ")
    val especie = readlnOrNull() ?: "Desconocida"

    print("Edad de la mascota (en años): ")
    val edad = readlnOrNull()?.toIntOrNull() ?: 0

    print("Peso de la mascota (en kg): ")
    val peso = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    println("\nDatos del dueño")

    print("Nombre del dueño: ")
    val nombreDueño = readlnOrNull() ?: "Sin nombre"

    print("Teléfono de contacto: ")
    val telefono = readlnOrNull() ?: "Sin teléfono"

    print("Correo electrónico: ")
    val email = readlnOrNull() ?: "Sin correo"

    // Crear instancias
    val mascota = Mascota(nombreMascota, especie, edad, peso)
    val dueno = Dueno(nombreDueño, telefono, email)

    // Mostrar resumen
    println("\n Información registrada:")
    println("Mascota: ${mascota.nombre}, Especie: ${mascota.especie}, Edad: ${mascota.edad}, Peso: ${mascota.peso}kg")
    println("Dueño: ${dueno.nombreDueño}, Teléfono: ${dueno.telefono}, Email: ${dueno.email}")
    println("\nRegistro de consulta")

    print("Descripción de la consulta: ")
    val descripcionConsulta = readlnOrNull() ?: "Consulta general"

    print("Costo base de la consulta: ")
    val costoBase = readlnOrNull()?.toDoubleOrNull() ?: 10000.0

// Simulación: número de mascotas atendidas en esta sesión
    print("¿Cuántas mascotas serán atendidas en esta consulta?: ")
    val cantidadMascotas = readlnOrNull()?.toIntOrNull() ?: 1

// Aplicar descuento si corresponde (uso de if)
    val costoTotalSinDescuento = costoBase * cantidadMascotas
    val descuento = if (cantidadMascotas > 1) 0.15 else 0.0
    val costoFinal = costoTotalSinDescuento * (1 - descuento)

// Crear consulta
    val consulta = Consulta(
        idConsulta = 1,
        descripcion = descripcionConsulta,
        costoConsulta = costoFinal,
        estado = "Pendiente"
    )

// Mostrar resultado
    println("\n Detalles de la consulta:")
    println("Motivo: ${consulta.descripcion}")
    println("Costo final: $${consulta.costoConsulta}")
    println("Estado: ${consulta.estado}")
// Simulación de agenda ocupada por día y hora
    val agendaPorDia = mutableMapOf(
        "28-10" to listOf("10:00", "15:00"),
        "29-10" to listOf("09:00", "11:00", "16:00")
    )

    print("\nIngresa el día y mes deseado para la consulta (formato: DD-MM): ")
    val diaMes = readlnOrNull() ?: "28-10"

    val horasOcupadas = agendaPorDia[diaMes] ?: emptyList()
    val todasLasHoras = listOf("09:00", "10:00", "11:00", "15:00", "16:00")

    val horasDisponibles = todasLasHoras.filterNot { it in horasOcupadas }

    if (horasDisponibles.isNotEmpty()) {
        println("Hay disponibilidad el $diaMes en los siguientes horarios:")
        horasDisponibles.forEach { println("- $it") }
    } else {
        println("No hay disponibilidad el $diaMes.")
        println("Sugerencia: intenta el 30-10 o 31-10.")
    }
    println("\n Resumen de la consulta registrada:")
    println("Dueño: ${dueno.nombreDueño}")
    println("Teléfono: ${dueno.telefono}")
    println("Email: ${dueno.email}")

    println("Mascota: ${mascota.nombre}")
    println("Especie: ${mascota.especie}")

    println("Motivo de consulta: ${consulta.descripcion}")
    println("Costo final: $${consulta.costoConsulta}")
    println("Estado: ${consulta.estado}")

}
