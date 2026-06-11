package conflyweight;

public class SinFlyweight {
    public static void main(String[] args) {
        // Cada bucle crea una nueva copia de la textura en memoria
        for (int i = 0; i < 3; i++) {
            Arbol copia = new Arbol("Roble", "textura_roble");
            copia.draw(i * 10, 20);
        }
    }
}

class Arbol {
    String tipo, textura;
    
    public Arbol(String tipo, String textura) {
        this.tipo = tipo;
        this.textura = textura;
    }
    
    public void draw(int x, int y) {
        System.out.println("Arbol [" + tipo + "] con [" + textura + "] creado de forma independiente en (" + x + ", " + y + ")");
    }
}