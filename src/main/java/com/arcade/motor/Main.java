package com.arcade.motor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MotorJuego motorJuego = new MotorJuego();
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("Bienvenido al juego!");

        while (true) {
            System.out.println("\nEstado actual: " + motorJuego.getEstadoActual());
            System.out.println("Ingrese un comando (INICIAR, PAUSAR, REANUDAR, SALIR):");
            input = scanner.nextLine().toUpperCase();

            switch (input) {
                case "INICIAR":
                    motorJuego.cambiarEstado(EstadoMotor.JUGANDO);
                    break;
                case "PAUSAR":
                    motorJuego.cambiarEstado(EstadoMotor.PAUSA);
                    break;
                case "REANUDAR":
                    motorJuego.cambiarEstado(EstadoMotor.JUGANDO);
                    break;
                case "SALIR":
                    System.out.println("Saliendo del juego...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Comando no reconocido. Intente de nuevo.");
                    break;
            }

            // Simulación del bucle de juego
            motorJuego.actualizar();
        }
    }
}