// ...existing code...
package com.arcade.motor;

import java.util.ArrayList;
import java.util.List;

public class MotorJuego {
    private EstadoMotor estadoActual;
    private List<EntidadVideojuego> entidades;
    private EntidadVideojuego jugador;
    private int puntuacion;

    public MotorJuego() {
        this.estadoActual = EstadoMotor.MENU;
        this.entidades = new ArrayList<>();
        this.puntuacion = 0;
    }

    public void cambiarEstado(EstadoMotor nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println("[SISTEMA] Motor cambia a estado: " + nuevoEstado);
    }

    public void registrarJugador(EntidadVideojuego jugador) {
        this.jugador = jugador;
        this.agregarEntidad(jugador);
    }

    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[SISTEMA] Entidad añadida: " + entidad.getNombre() + " en (" + entidad.getX() + "," + entidad.getY() + ")");
    }

    public void eliminarEntidad(EntidadVideojuego entidad) {
        entidades.remove(entidad);
        System.out.println("[SISTEMA] Entidad eliminada: " + entidad.getNombre());
    }

    public void actualizar() {
        if (this.estadoActual != EstadoMotor.JUGANDO) {
            System.out.println("[LOOP] Juego pausado o fuera de partida. Esperando actualización...");
            return;
        }

        System.out.println("\n--- [ACTUALIZANDO FRAME DEL MOTOR] ---");
        
        List<EntidadVideojuego> copiaEntidades = new ArrayList<>(entidades);
        List<EntidadVideojuego> aEliminar = new ArrayList<>();

        for (EntidadVideojuego entidad : copiaEntidades) {
            entidad.actualizar();

            if (entidad.getTipo().equalsIgnoreCase("ENEMIGO") && jugador != null) {
                entidad.actualizarComportamientoIA(jugador);
            }

            if (jugador != null && entidad != jugador) {
                if (jugador.colisionaCon(entidad)) {
                    gestionarColision(entidad, aEliminar);
                }
            }
        }

        for (EntidadVideojuego entidad : aEliminar) {
            eliminarEntidad(entidad);
        }

        if (jugador != null && jugador.getVida() <= 0) {
            System.out.println("[CRÍTICO] ¡La nave del jugador ha sido destruida!");
            cambiarEstado(EstadoMotor.GAME_OVER);
        }
    }

    private void gestionarColision(EntidadVideojuego entidad, List<EntidadVideojuego> listaEliminar) {
        System.out.println("[COLISIÓN DETECTADA] " + jugador.getNombre() + " chocó con " + entidad.getNombre());
        
        if (entidad.getTipo().equalsIgnoreCase("ENEMIGO")) {
            jugador.recibirDanio(25);
            listaEliminar.add(entidad);
        } else if (entidad.getTipo().equalsIgnoreCase("PREMIO")) {
            puntuacion += 100;
            System.out.println("[PREMIO] Recompensa obtenida. Puntuación: " + puntuacion);
            listaEliminar.add(entidad);
        }
    }

    // ...existing code...
    public EstadoMotor getEstadoActual() { return estadoActual; }
    public EntidadVideojuego getJugador() { return jugador; }
    public int getPuntuacion() { return puntuacion; }

    // ----------------- Nuevos métodos añadidos -----------------

    /**
     * Quick Save: genera un String JSON con el estado actual del motor, jugador y entidades.
     */
    public String quickSave() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"estado\":\"").append(estadoActual).append("\",");
        sb.append("\"puntuacion\":").append(puntuacion).append(",");

        if (jugador != null) {
            sb.append("\"jugador\":{");
            sb.append("\"nombre\":\"").append(escape(jugador.getNombre())).append("\",");
            sb.append("\"tipo\":\"").append(escape(jugador.getTipo())).append("\",");
            sb.append("\"x\":").append(jugador.getX()).append(",");
            sb.append("\"y\":").append(jugador.getY()).append(",");
            sb.append("\"w\":").append(jugador.getW()).append(",");
            sb.append("\"h\":").append(jugador.getH()).append(",");
            sb.append("\"vida\":").append(jugador.getVida());
            sb.append("},");
        } else {
            sb.append("\"jugador\":null,");
        }

        sb.append("\"entidades\":[");
        for (int i = 0; i < entidades.size(); i++) {
            EntidadVideojuego e = entidades.get(i);
            sb.append("{");
            sb.append("\"nombre\":\"").append(escape(e.getNombre())).append("\",");
            sb.append("\"tipo\":\"").append(escape(e.getTipo())).append("\",");
            sb.append("\"x\":").append(e.getX()).append(",");
            sb.append("\"y\":").append(e.getY()).append(",");
            sb.append("\"w\":").append(e.getW()).append(",");
            sb.append("\"h\":").append(e.getH()).append(",");
            sb.append("\"vida\":").append(e.getVida());
            sb.append("}");
            if (i < entidades.size() - 1) sb.append(",");
        }
        sb.append("]");

        sb.append("}");
        String result = sb.toString();
        System.out.println("[QUICKSAVE] Estado serializado -> " + result);
        return result;
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /**
     * Simula el desplazamiento del jugador por direcciones básicas.
     * Requiere que EntidadVideojuego tenga setX/setY y getX/getY.
     */
    public void desplazarJugador(String direccion) {
        if (jugador == null) {
            System.out.println("[INPUT] No hay jugador registrado para desplazar.");
            return;
        }
        int dx = 0, dy = 0;
        switch (direccion.toUpperCase()) {
            case "ARRIBA": dy = -1; break;
            case "ABAJO": dy = 1; break;
            case "IZQUIERDA": dx = -1; break;
            case "DERECHA": dx = 1; break;
            default:
                System.out.println("[INPUT] Dirección desconocida: " + direccion);
                return;
        }

        // Asumimos existencia de setters en EntidadVideojuego
        jugador.setX(jugador.getX() + dx);
        jugador.setY(jugador.getY() + dy);
        System.out.println("[INPUT] Jugador desplazado " + direccion + " -> (" + jugador.getX() + "," + jugador.getY() + ")");
    }

    /**
     * Procesa comandos de alto nivel desde una consola simulada.
     * Ejemplos: "INICIAR", "PAUSAR", "REANUDAR", "GAME_OVER", "QUICKSAVE", "ARRIBA", etc.
     */
    public void procesarComando(String cmd) {
        if (cmd == null) return;
        String c = cmd.trim().toUpperCase();
        switch (c) {
            case "INICIAR":
                cambiarEstado(EstadoMotor.JUGANDO);
                break;
            case "PAUSAR":
                cambiarEstado(EstadoMotor.PAUSA);
                break;
            case "REANUDAR":
                cambiarEstado(EstadoMotor.JUGANDO);
                break;
            case "GAME_OVER":
                cambiarEstado(EstadoMotor.GAME_OVER);
                break;
            case "QUICKSAVE":
                quickSave();
                break;
            case "ARRIBA":
            case "ABAJO":
            case "IZQUIERDA":
            case "DERECHA":
                desplazarJugador(c);
                break;
            default:
                System.out.println("[INPUT] Comando no reconocido: " + cmd);
        }
    }
    // ----------------- Fin de nuevos métodos -----------------
}