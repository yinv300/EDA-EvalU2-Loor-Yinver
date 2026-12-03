public class Main {
    public static void main(String[] args) {
        // Prueba TODO 1: Insercion y visualizacion de Arbol Binario de Busqueda (BST)
        ArbolBST arbol = new ArbolBST();
        int[] valoresArbol = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valoresArbol) {
            arbol.insertar(v);
        }
        arbol.mostrarArbol();

        // Prueba TODO 2: Insercion de conjunto de datos en Tabla Hash sin colisiones (capacidad = 7)
        TablaHashSimple tabla = new TablaHashSimple(7);
        String[] claves = {"D3", "A0", "B1", "C2"};
        String[] valores = {"Sensor Humedad", "Estacion Clima", "Valvula Riego", "Medidor Caudal"};
        tabla.insertarConjunto(claves, valores);
        tabla.mostrarTabla();
    }
}
