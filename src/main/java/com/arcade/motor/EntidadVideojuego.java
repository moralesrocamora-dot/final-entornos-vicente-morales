package com.arcade.motor;

public abstract class EntidadVideojuego {
    private String nombre;
    private int x;
    private int y;
    private int ancho;
    private int alto;
    private int vida;

    public EntidadVideojuego(String nombre, int x, int y, int ancho, int alto, int vida) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.vida = vida;
    }

    public abstract String getTipo();

    public void actualizar() {
        // Lógica para actualizar el estado de la entidad
    }

    public boolean colisionaCon(EntidadVideojuego otraEntidad) {
        return this.x < otraEntidad.x + otraEntidad.ancho &&
               this.x + this.ancho > otraEntidad.x &&
               this.y < otraEntidad.y + otraEntidad.alto &&
               this.y + this.alto > otraEntidad.y;
    }

    public void recibirDanio(int cantidad) {
        this.vida -= cantidad;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getVida() {
        return vida;
    }
}