public class TablaHashSimple {
    private EntradaHash[] tabla;
    private int capacidad;

    public TablaHashSimple(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
    }

    public int calcularIndice(String clave) {
        if (clave == null || capacidad <= 0) {
            return 0;
        }
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

    public void insertar(String clave, String valor) {
        if (clave == null || capacidad <= 0) {
            return;
        }
        int indice = calcularIndice(clave);
        if (indice >= 0 && indice < capacidad && tabla[indice] == null) {
            tabla[indice] = new EntradaHash(clave, valor);
        }
    }

    public void insertarConjunto(String[] claves, String[] valores) {
        if (claves == null || valores == null || claves.length != valores.length) {
            return;
        }
        for (int i = 0; i < claves.length; i++) {
            insertar(claves[i], valores[i]);
        }
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            if (tabla[i] != null) {
                System.out.println("Cubeta [" + i + "]: " + tabla[i].clave + " -> " + tabla[i].valor);
            } else {
                System.out.println("Cubeta [" + i + "]: vacia");
            }
        }
    }
}
