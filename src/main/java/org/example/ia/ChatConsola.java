package org.example.ia;

import dev.langchain4j.model.chat.ChatModel;

import java.util.Scanner;

public class ChatConsola {

    public static void main(String[] args) {
        ChatModel modelo = ChatModelProvider.getChatModel();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Chat con el modelo. Escribe 'salir' para terminar.");

        while (true) {
            System.out.print("\nTú: ");
            String mensaje = scanner.nextLine().trim();

            if (mensaje.equalsIgnoreCase("salir")) {
                break;
            }
            if (mensaje.isEmpty()) {
                continue;
            }

            try {
                String respuesta = modelo.chat(mensaje);
                System.out.println("IA: " + respuesta);
            } catch (Exception e) {
                System.out.println("Error al hablar con el modelo: " + e.getMessage());
            }
        }

        System.out.println("¡Hasta luego!");
    }
}
