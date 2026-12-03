# Evaluacion Practica Unidad 2 — Estructuras de Datos y Algoritmos (CDS-0202)

**Institucion:** ESPAM MFL • Carrera de Ingenieria en Desarrollo de Software (Modalidad En Linea)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Evaluacion Oficial:** Miercoles 02 de Diciembre de 2026  
**Ponderacion Parte Practica:** **3.00 puntos** (complemento a las 14 preguntas teoricas de 7.00 puntos = **10.00 puntos totales**)  
**Tiempo Total del Examen (Teoria + Practica):** **110 minutos**

---

## Importante sobre la Entrega

1. **Durante el examen (en los 110 minutos):** esta parte practica **NO solicita informe PDF**. La entrega practica del examen finaliza exclusivamente en su **repositorio de GitHub** con el codigo completado, las **2 incidencias (Issues)**, las **2 ramas**, los commits y los **Pull Requests hacia la rama `main`**.
2. **Respuesta obligatoria en la Pregunta 15 en Moodle:** al finalizar su flujo en GitHub, debe **pegar en el cuadro de respuesta de la Pregunta 15 en Moodle el enlace URL publico de su repositorio de GitHub** donde se encuentra el codigo de la practica (ej. `https://github.com/su-usuario/EDA-EvalU2-Apellido-Nombre`). El docente calificara manualmente los **3.00 puntos** revisando dicho repositorio.
3. **Informe PDF posterior (segunda tarea en Moodle):** el informe PDF documentando esta practica podra subirse hasta el **Domingo 06 de Diciembre de 2026 a las 23:30**.
4. **Compilacion obligatoria en cada TODO:** cada `TODO` esta aislado en su propio archivo para que el proyecto base y cada rama por separado compilen y se ejecuten sin errores de compilacion.

---

## Estructura del Proyecto Base

```text
eval_u2_eda_base/
├── .gitignore
├── README.md
└── src/
    ├── NodoBST.java          # Provisto completo: nodo entero para el BST
    ├── ArbolBST.java         # TODO 1 (Issue #1 - 1.50 pts): insertar y mostrar arbol
    ├── EntradaHash.java      # Provisto completo: par clave-valor
    ├── TablaHashSimple.java  # TODO 2 (Issue #2 - 1.50 pts): insertar conjunto sin colisiones
    └── Main.java             # Provisto completo: pruebas de ArbolBST y TablaHashSimple
```

---

## Compilacion y Ejecucion Local

Ejecute estos comandos desde la raiz del proyecto en su terminal (o use Run/Ejecutar en VS Code o IntelliJ IDEA):

```bash
javac -d out src/*.java
java -cp out Main
```

En Windows PowerShell (si `src/*.java` no expande automaticamente en su consola):

```powershell
javac -d out src/NodoBST.java src/ArbolBST.java src/EntradaHash.java src/TablaHashSimple.java src/Main.java
java -cp out Main
```

Desde el inicio, el codigo base **ya compila y ejecuta** sin errores. Debe verificar que siga compilando despues de completar **cada `TODO`** antes de hacer `push`.

---

## Flujo Obligatorio de Resolucion en Git y GitHub (Paso a Paso)

### Paso 1: Subir el codigo base a su repositorio en `main`
1. Cree un repositorio publico en su cuenta de GitHub llamado `EDA-EvalU2-Apellido-Nombre` (sin inicializar con archivos si ya tiene esta carpeta local).
2. Inicialice Git dentro de la carpeta del proyecto y suba el codigo base intacto a la rama `main`:

```bash
git init
git branch -M main
git add .
git commit -m "chore: subir codigo base compilable evaluacion unidad 2 EDA"
git remote add origin https://github.com/SU-USUARIO/EDA-EvalU2-Apellido-Nombre.git
git push -u origin main
```

### Paso 2: Crear las 2 Incidencias (Issues) en GitHub
En la pestana **Issues** de su repositorio en GitHub, cree dos incidencias antes de programar:
- **Issue #1:** `TODO 1: Implementar insercion y recorrido Inorden en ArbolBST`
- **Issue #2:** `TODO 2: Implementar funcion hash e insercion de conjunto sin colisiones en TablaHashSimple`

### Paso 3: Resolver TODO 1 en su rama propia y abrir Pull Request a `main`
1. Cree y cambie a la rama desde `main`:
```bash
git checkout -b feat/todo-1-arbol-bst
```
2. Complete `TODO 1` en `src/ArbolBST.java`.
3. Compile y ejecute para confirmar que su rama compila al 100%:
```bash
javac -d out src/*.java
java -cp out Main
```
4. Guarde, suba la rama a GitHub y cree el **Pull Request** hacia `main` colocando `Closes #1` en la descripcion:
```bash
git add src/ArbolBST.java
git commit -m "feat: implementar insercion y visualizacion Inorden en ArbolBST (Closes #1)"
git push -u origin feat/todo-1-arbol-bst
```
5. En GitHub, haga clic en **Compare & pull request** -> base: `main` <- compare: `feat/todo-1-arbol-bst`, escriba `Closes #1` y ejecute el merge hacia `main` (o vuelva a `main` para continuar con el segundo TODO).

### Paso 4: Volver a `main`, resolver TODO 2 en su rama propia y abrir Pull Request a `main`
1. Regrese y actualice `main`:
```bash
git checkout main
git pull origin main
git checkout -b feat/todo-2-tabla-hash
```
2. Complete `TODO 2` en `src/TablaHashSimple.java`.
3. Compile y ejecute para verificar la entrega completa del `TODO 2`:
```bash
javac -d out src/*.java
java -cp out Main
```
4. Suba la rama a GitHub y abra el **Pull Request** hacia `main` con `Closes #2`:
```bash
git add src/TablaHashSimple.java
git commit -m "feat: implementar funcion hash e insercion sin colisiones (Closes #2)"
git push -u origin feat/todo-2-tabla-hash
```
5. Realice el **Pull Request** hacia `main` incluyendo `Closes #2` y verifique que las dos incidencias queden cerradas y los cambios integrados en `main`.

---

## Detalle Tecnico de los 2 TODO a Resolver

### TODO 1 — `src/ArbolBST.java` (Issue #1 • 1.50 pts)
Implementar la insercion y visualizacion ordenada del Arbol Binario de Busqueda:
1. `insertar(int valor)`: asignar `raiz = insertarRecursivo(raiz, valor);`.
2. `insertarRecursivo(NodoBST actual, int valor)`:
   - Caso base: si `actual == null`, retornar `new NodoBST(valor)`.
   - Si `valor < actual.dato`, actualizar `actual.izquierdo = insertarRecursivo(actual.izquierdo, valor)`.
   - Si `valor > actual.dato`, actualizar `actual.derecho = insertarRecursivo(actual.derecho, valor)`.
   - Si es igual, ignorar el duplicado y retornar `actual`.
3. `mostrarArbol()` e `inordenRecursivo(NodoBST actual)`:
   - Imprimir en orden **Izquierdo -> Raiz -> Derecho** con `System.out.print(" " + actual.dato);`.
   - Salida esperada para `{50, 30, 70, 20, 40, 60, 80}`:
     `Arbol BST (Inorden): 20 30 40 50 60 70 80`

### TODO 2 — `src/TablaHashSimple.java` (Issue #2 • 1.50 pts)
Implementar la funcion de dispersion modular e insercion de un conjunto de datos sin colisiones:
1. `calcularIndice(String clave)`:
   - Recorrer `clave` caracter por caracter sumando `(int) clave.charAt(i)`.
   - Retornar `Math.abs(suma) % capacidad`.
2. `insertar(String clave, String valor)`:
   - Calcular `int indice = calcularIndice(clave);`.
   - Validar que `tabla[indice] == null` (o si la clave ya existe, actualizarla) y guardar `new EntradaHash(clave, valor)`.
3. `insertarConjunto(String[] claves, String[] valores)`:
   - Validar que ambos arreglos no sean nulos y tengan la misma longitud.
   - Recorrer con un ciclo `for` invocando `insertar(claves[i], valores[i])`.
4. Para el conjunto `{"D3", "A0", "B1", "C2"}` con capacidad `7`, los indices calculados caen sin colisiones en las cubetas:
   - `"D3"` (ASCII `68 + 51 = 119`, `119 % 7 = 0`) -> `Cubeta [0]`
   - `"A0"` (ASCII `65 + 48 = 113`, `113 % 7 = 1`) -> `Cubeta [1]`
   - `"B1"` (ASCII `66 + 49 = 115`, `115 % 7 = 3`) -> `Cubeta [3]`
   - `"C2"` (ASCII `67 + 50 = 117`, `117 % 7 = 5`) -> `Cubeta [5]`

---

## Salida Esperada en Consola (Proyecto Completo Integrado)

```text
Arbol BST (Inorden): 20 30 40 50 60 70 80
Cubeta [0]: D3 -> Sensor Humedad
Cubeta [1]: A0 -> Estacion Clima
Cubeta [2]: vacia
Cubeta [3]: B1 -> Valvula Riego
Cubeta [4]: vacia
Cubeta [5]: C2 -> Medidor Caudal
Cubeta [6]: vacia
```

---

## Lista de Verificacion Antes de Finalizar el Examen

- [ ] Codigo base subido originalmente en `main`.
- [ ] **Issue #1** e **Issue #2** creados en GitHub.
- [ ] Rama para **TODO 1** y rama para **TODO 2** creadas desde `main`, compilando cada una sin errores.
- [ ] **Pull Requests** hacia `main` creados y vinculados con `Closes #1` y `Closes #2`.
- [ ] El proyecto completo compila y genera exactamente el recorrido Inorden y las 4 cubetas sin colisiones.
- [ ] **Enlace URL de su repositorio GitHub pegado como respuesta en la Pregunta 15 de Moodle** antes de enviar el cuestionario.
- [ ] Recuerde subir el **Informe PDF** en la segunda tarea de Moodle hasta el **Domingo 06 de Diciembre de 2026 a las 23:30**.
