public class ArbolBST {
    private NodoBST raiz;

    public ArbolBST() {
        this.raiz = null;
    }

    public void insertar(int valor) {
        // TODO 1 (Issue #1): Actualizar raiz llamando a insertarRecursivo(raiz, valor).
        raiz = insertarRecursivo(raiz, valor);
    }

    private NodoBST insertarRecursivo(NodoBST actual, int valor) {
        // TODO 1 (Issue #1): Implementar insercion en Arbol Binario de Busqueda (izquierdo < raiz < derecho).
        // Si actual == null, retornar new NodoBST(valor). Ignorar duplicados.
        return actual;
    }

    public void mostrarArbol() {
        // TODO 1 (Issue #1): Recorrer el arbol en Inorden para mostrar todos sus valores ordenados.
        System.out.print("Arbol BST (Inorden):");
        inordenRecursivo(raiz);
        System.out.println();
    }

    private void inordenRecursivo(NodoBST actual) {
        // TODO 1 (Issue #1): Imprimir " " + actual.dato siguiendo el orden Izquierdo -> Raiz -> Derecho.
    }
}
