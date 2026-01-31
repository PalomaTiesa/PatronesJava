package nuevopoo;

import processing.core.PApplet;

public class POO extends PApplet {

    // El motor que arranca la aplicación
    public static void main(String[] args) {
        PApplet.main("nuevopoo.poo.POO");
    }

    public void settings() {
        size(600, 600);
    }

    public void setup() {
        // Configuraciones que ocurren una sola vez
        background(0); // Fondo negro inicial
    }

    public void draw() {
        // Si no quieres que el rectángulo deje rastro, descomenta la línea de abajo:
        // background(0);

        stroke(255);
        strokeWeight(4);
        fill(150);
        rect(0, 0, 100, 100);
    }
}