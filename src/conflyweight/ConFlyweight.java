package conflyweight;

import java.util.HashMap;

public class ConFlyweight {
    public static void main(String[] args) {
        // La fábrica comparte la instancia de la textura
        for (int i = 0; i < 3; i++) {
            ArbolCompartido compartido = Fabrica.getArbol("Roble");
            compartido.draw(i * 10, 20);
        }
    }
}

class Fabrica {
    private static final HashMap<String, ArbolCompartido> pool = new HashMap<>();

    public static ArbolCompartido getArbol(String tipo) {
        if (!pool.containsKey(tipo)) {
            pool.put(tipo, new ArbolCompartido(tipo, "textura_" + tipo.toLowerCase()));
            System.out.println("-> [MEMORIA]: Objeto '" + tipo + "' creado por PRIMERA vez.");
        }
        return pool.get(tipo);
    }
}

class ArbolCompartido {
    String tipo, textura;

    public ArbolCompartido(String tipo, String textura) {
        this.tipo = tipo;
        this.textura = textura;
    }

    public void draw(int x, int y) {
        System.out.println("Dibujando arbol [" + tipo + "] usando [" + textura + "] en (" + x + ", " + y + ")");
    }
}