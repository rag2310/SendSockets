package org.example

import com.corundumstudio.socketio.Configuration
import com.corundumstudio.socketio.SocketIOServer
import java.util.Scanner

fun main() {
    // --- CONFIGURACIÓN SERVIDOR 1 (PUBLISHER) ---
    val configPub = Configuration()
    configPub.hostname = "0.0.0.0"
    configPub.port = 9092
    configPub.context = "/soaang-publisher/wss" // Path específico 1

    val serverPublisher = SocketIOServer(configPub)
    serverPublisher.addConnectListener { println("[Publisher 9092] Cliente conectado") }
    serverPublisher.start()

    // --- CONFIGURACIÓN SERVIDOR 2 (NOTIFIER) ---
    val configNotif = Configuration()
    configNotif.hostname = "0.0.0.0"
    configNotif.port = 9093 // OJO: Puerto diferente
    configNotif.context = "/soaang-notifier/wss" // Path específico 2

    val serverNotifier = SocketIOServer(configNotif)
    serverNotifier.addConnectListener { println("[Notifier 9093] Cliente conectado") }
    serverNotifier.start()

    println("--- SISTEMA INICIADO ---")
    println("Publisher corriendo en :9092/soaang-publisher/wss")
    println("Notifier corriendo en  :9093/soaang-notifier/wss")
    println("Escribe 'p:mensaje' para Publisher o 'n:mensaje' para Notifier")

    val scanner = Scanner(System.`in`)
    while (true) {
        val input = scanner.nextLine()

        if (input.equals("exit", ignoreCase = true)) {
            break
        }

        if (input.startsWith("p:")) {
            // Enviar al Publisher
            val msg = input.substring(2)
            if (msg.equals("global", ignoreCase = true)) {
                val dataToSend = mapOf(
                    "vaApp" to "eehoh",
                    "vaDispositive" to "android",
                    "vaTypeApp" to "pro",
                    "vaVersion" to "1.0.1"
                )
                serverPublisher.broadcastOperations.sendEvent("soaang-application-alerts", dataToSend)
            } else {
                serverPublisher.broadcastOperations.sendEvent("soaang-application-alerts", msg)
            }
            println("Enviado a Publisher: $msg")
        } else if (input.startsWith("n:")) {
            // Enviar al Notifier
            val msg = input.substring(2)
            if (msg.equals("update_app", ignoreCase = true)) {
                val dataToSend = mapOf(
                    "assistance_id" to 12345,
                    "client_id" to "1",
                    "CreatedAt" to "2026-01-09 15:30:00",
                    "message" to "El proveedor ha aceptado la solicitud, y tiene que actualizar",
                    "provider_contact_id" to 76,
                    "Type" to "update_app",
                    "username" to "usuario_demo"
                )
                serverNotifier.broadcastOperations.sendEvent("CLIENT-1-PROVIDER-CONTACT-76", dataToSend)
            } else {
                serverNotifier.broadcastOperations.sendEvent("CLIENT-1-PROVIDER-CONTACT-76", msg)
            }
            println("Enviado a Notifier: $msg")
        }
    }

    serverPublisher.stop()
    serverNotifier.stop()
}