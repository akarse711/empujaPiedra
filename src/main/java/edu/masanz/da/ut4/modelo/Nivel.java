package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {
    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;


    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        try {

        } catch (RuntimeException e) { }
    }

    public Personaje buscarPersonaje() {
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {

        return false;
    }

    public int getFilas() {
        return 0;
    }

    public int getColumnas() {
        return 0;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        int playerRow = personaje.getFila();
        int playerColumn = personaje.getColumna();
        if (accion == null || accion.isBlank()) {
            return false;
        }
        switch (accion) {
            case "W":
                playerRow--;
                break;
            case "A":
                playerColumn--;
                break;
            case "S":
                playerRow++;
                break;
            case "D":
                playerColumn++;
                break;
            default:
                return false;
        }
        personaje.setFila(playerRow);
        personaje.setColumna(playerColumn);

        return true;
    }

    public void mostrarMapa() {
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 6; columna++) {
                if(fila == 2 && columna == 1) {
                    GUI.mostrarCasilla(Const.JUGADOR);
                }
                GUI.mostrarCasilla(Const.LIBRE);
            }

            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
    this.nivelActual = nivelInicial;

    }

    public void siguienteNivel() {

    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
