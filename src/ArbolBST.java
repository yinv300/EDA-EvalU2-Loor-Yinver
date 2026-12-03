public class ArbolBST {
    private NodoBST raiz;

    public ArbolBST() {
        this.raiz = null;
    }

    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private NodoBST insertarRecursivo(NodoBST actual, int valor) {
        if (actual == null) {
            return new NodoBST(valor);
        }
        if (valor < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        return actual;
    }

    public void mostrarArbol() {
        System.out.print("Arbol BST (Inorden):");
        inordenRecursivo(raiz);
        System.out.println();
    }

    private void inordenRecursivo(NodoBST actual) {
        if (actual == null) {
            return;
        }
        inordenRecursivo(actual.izquierdo);
        System.out.print(" " + actual.dato);
        inordenRecursivo(actual.derecho);
    }
}
