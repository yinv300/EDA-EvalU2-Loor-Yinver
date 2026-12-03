public class TablaHashSimple {
    private EntradaHash[] tabla;
    private int capacidad;

    public TablaHashSimple(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
    }

    public int calcularIndice(String clave) {
        // TODO 2 (Issue #2): Sumar los codigos ASCII de cada caracter de 'clave'
        // y retornar Math.abs(suma) % capacidad.
        return 0;
    }

    public void insertar(String clave, String valor) {
        // TODO 2 (Issue #2): Calcular el indice con calcularIndice(clave).
        // Verificar que la cubeta este vacia (tabla[indice] == null) y guardar new EntradaHash(clave, valor).
    }

    public void insertarConjunto(String[] claves, String[] valores) {
        // TODO 2 (Issue #2): Validar que ambos arreglos tengan la misma longitud y recorrerlos
        // llamando a insertar(claves[i], valores[i]) para cargar el conjunto completo sin colisiones.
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
