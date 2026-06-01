package com.arcade.motor;

import java.util.Scanner;

public class GestorEntradas {
    private Scanner scanner;

    public GestorEntradas() {
        this.scanner = new Scanner(System.in);
    }

    public void procesarEntrada() {
        System.out.print("Ingrese un comando (ARRIBA, ABAJO, ACCION, RECIBIR_DANIO): ");
        String comando = scanner.nextLine().toUpperCase();

        switch (comando) {
            case "ARRIBA":
                desplazarEntidad("ARRIBA");
                break;
            case "ABAJO":
                desplazarEntidad("ABAJO");
                break;
            case "ACCION":
                pulsarBotonAccion();
                break;
            case "RECIBIR_DANIO":
                recibirDanio();
                break;
            default:
                System.out.println("[ERROR] Comando no reconocido.");
        }
    }

    private void desplazarEntidad(String direccion) {
        System.out.println("[MOVIMIENTO] Entidad se desplaza hacia " + direccion);
        // Lógica para mover la entidad en la dirección especificada
    }

    private void pulsarBotonAccion() {
        System.out.println("[ACCION] Botón de acción pulsado.");
        // Lógica para ejecutar la acción correspondiente
    }

    private void recibirDanio() {
        System.out.println("[DANO] Entidad ha recibido daño.");
        // Lógica para gestionar el daño recibido
    }
}