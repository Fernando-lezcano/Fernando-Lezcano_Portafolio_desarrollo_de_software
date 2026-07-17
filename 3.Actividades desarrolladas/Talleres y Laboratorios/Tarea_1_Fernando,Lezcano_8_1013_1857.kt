fun main() {
//FERNANDO LEZCANO 8-1013-1857
    //
    // variables principales
    var nombre = ""
    var apellido = ""
    var edad = 0
    var genero = ""
    var pago: Int
    var opcion: Int
    var metodoPago = ""
//inicio del bucle del menu
    do {
        println("""
            ---------------------
            TRANSPORTE UTP S.A.       
            ---------------------
            1. Registrar pasajero       
            2. Comprar boleto           
            3. Salir                    
            ---------------------
        """)

        print("Seleccione una opcion: ")
        opcion = try { readln().toInt() } catch (_: Exception) { 0 }

        //inicio del menu when
        when (opcion) {

            //la opcion 1 se validad en la seccion de valicidaciones
            1 -> {
                nombre = leerNombre("Ingrese nombre: ")
                apellido = leerNombre("Ingrese apellido: ")
                edad = leerEdad()
                genero = leerGenero()

                println("Pasajero registrado correctamente\n")
            }

            //opcion 2 toma valores validados y aplica descuentos
            2 -> {
                if (nombre.isEmpty()) {
                    println("Primero debe registrar un pasajero\n")
                } else {

                    val nombreCompleto = "$nombre $apellido"
                    val precioBase = 20.0
                    var descuento = 0.0

                    // DESCUENTO
                    if (edad < 12) {
                        descuento = 0.05
                    } else if ((genero == "F" && edad > 57) || (genero == "M" && edad > 62)) {
                        descuento = 0.15
                    }

                    val total = precioBase - (precioBase * descuento)

                    // menu para el tipo de pago
                    do {
                        println(
                            """
                        ---------------------
                        Tipo de pago       
                        ---------------------
                        1. Visa       
                        2. Clave            
                        3. Cheque 
                        4. Efectivo
                        5. Transferencia 
                        ---------------------
                        """
                        )
                        print("Seleccione un tipo de pago (1-5): ")

                        pago = try { readln().toInt() } catch (_: Exception) { 0 }

                        when (pago) {

                            1 -> metodoPago="Visa"
                            2 -> metodoPago="Clave"
                            3 -> metodoPago="Cheque"
                            4 -> metodoPago="Efectivo"
                            5 -> metodoPago="Transferencia"
                            else -> println("ESTAS COLOCANDO UNA OPCION INVALIDA.")
                        }
                    } while (pago !in 1..5)




                    //impresion de la factura
                    println("""
                        
                        ----- TRANSPORTE UTP S.A. -----
                        RUC: 01-2531-4507
                        -------------------------------
                        TERMINAL PRINCIPAL
                        -------------------------------
                        CLIENTE: $nombreCompleto
                        EDAD: $edad
                        GENERO: $genero
                        PAGO: $metodoPago
                        COSTO: B/. ${"%.2f".format(total)}
                        --------------------------------
                        BUEN VIAJE!
                        
                    """)
                }
            }

            //opcion que me saca del bucle del menu
            3 -> println("Saliendo del sistema...")

            else -> println("Opcion invalida\n")
        }

    } while (opcion != 3)
}


//funcion: validacion del nombre y apellido
fun leerNombre(mensaje: String): String {
    var texto: String

    do {
        print(mensaje)
        texto = readln().trim()

        if (texto.isEmpty()) {
            println("No puede estar vacío")
        } else if (!texto.all { it.isLetter() || it.isWhitespace() }) {
            println("Solo letras y espacios")
        }

    } while (texto.isEmpty() || !texto.all { it.isLetter() || it.isWhitespace() })

    return texto
}


// funcion: validad la edad
fun leerEdad(): Int {
    var edad: Int

    do {
        print("Ingrese edad : ")

        edad = try {
            val n = readln().toInt()
            if (n !in 1..120) {
                println("Debe ser mayor a 1 y menor o igual de 120")
                0
            } else n
        } catch (_: Exception) {
            println("Solo números")
            0
        }

    } while (edad !in 1..120)

    return edad
}


// funcion: validad el genero
fun leerGenero(): String {
    var genero: String

    do {
        print("Ingrese genero (M/F): ")
        genero = readln().uppercase()

        if (genero != "M" && genero != "F") {
            println("Solo M o F")
        }

    } while (genero != "M" && genero != "F")

    return genero
}