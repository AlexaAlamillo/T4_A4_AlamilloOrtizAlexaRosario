/*
 * TDA GRAFOS EN JAVA
 *
 * Referencia:
 * Joyanes Aguilar, Luis y Zahonero Martinez, Ignacio.
 * Estructuras de datos en Java, primera edicion.
 *
 * Consulta:
 * https://www.luminpdf.com/app/pdf/viewer/libro-estructura-de-datos-en-java-joyanes-1ed-6b0cc4874f010868eceba8db
 *
 */




import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


// CLASE VERTICE
// ==========================================

class Vertice {

    String nombre;
    int numVertice;

    public Vertice(String x) {
        nombre = x;
        numVertice = -1;
    }

    public String nomVertice() {
        return nombre;
    }

    public boolean equals(Vertice n) {
        return nombre.equals(n.nombre);
    }

    public void asigVert(int n) {
        numVertice = n;
    }

    public String toString() {
        return nombre + " (" + numVertice + ")";
    }
}


// GRAFO MEDIANTE MATRIZ DE ADYACENCIA
// ==========================================

class GrafoMatriz {

    int numVerts;
    static int MaxVerts = 20;

    Vertice[] verts;
    int[][] matAd;

    public GrafoMatriz() {
        this(MaxVerts);
    }

    public GrafoMatriz(int mx) {
        matAd = new int[mx][mx];
        verts = new Vertice[mx];

        for (int i = 0; i < mx; i++) {
            for (int j = 0; j < mx; j++) {
                matAd[i][j] = 0;
            }
        }

        numVerts = 0;
    }

    // Buscar numero de vertice
    public int numVertice(String vs) {

        Vertice v = new Vertice(vs);

        for (int i = 0; i < numVerts; i++) {
            if (verts[i].equals(v)) {
                return i;
            }
        }

        return -1;
    }

    // Agregar vertice
    public void nuevoVertice(String nom) {

        if (numVerts >= verts.length) {
            System.out.println("El grafo esta lleno.");
            return;
        }

        if (numVertice(nom) == -1) {
            Vertice v = new Vertice(nom);
            v.asigVert(numVerts);
            verts[numVerts] = v;
            numVerts++;

            System.out.println("Vertice agregado.");
        } else {
            System.out.println("El vertice ya existe.");
        }
    }

    // Agregar arco por nombres
    public void nuevoArco(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        nuevoArco(va, vb);
    }

    // Agregar arco por numeros
    public void nuevoArco(int va, int vb) throws Exception {

        if (va < 0 || vb < 0 ||
            va >= numVerts || vb >= numVerts) {
            throw new Exception("Vertice no existe.");
        }

        matAd[va][vb] = 1;

        System.out.println("Arco agregado.");
    }

    // Comprobar adyacencia por nombres
    public boolean adyacente(String a, String b)
            throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        return adyacente(va, vb);
    }

    // Comprobar adyacencia por numeros
    public boolean adyacente(int va, int vb)
            throws Exception {

        if (va < 0 || vb < 0 ||
            va >= numVerts || vb >= numVerts) {
            throw new Exception("Vertice no existe.");
        }

        return matAd[va][vb] == 1;
    }

    // Eliminar arco
    public void eliminarArco(int va, int vb)
            throws Exception {

        if (va < 0 || vb < 0 ||
            va >= numVerts || vb >= numVerts) {
            throw new Exception("Vertice no existe.");
        }

        matAd[va][vb] = 0;

        System.out.println("Arco eliminado.");
    }

    // Mostrar matriz
    public void mostrar() {

        System.out.println("\nMATRIZ DE ADYACENCIA");

        System.out.print("    ");

        for (int i = 0; i < numVerts; i++) {
            System.out.print(verts[i].nombre + " ");
        }

        System.out.println();

        for (int i = 0; i < numVerts; i++) {

            System.out.print(verts[i].nombre + "   ");

            for (int j = 0; j < numVerts; j++) {
                System.out.print(matAd[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Recorrido en anchura BFS
    public void anchura(int inicio) {

        if (inicio < 0 || inicio >= numVerts) {
            System.out.println("Vertice no valido.");
            return;
        }

        boolean[] visitado = new boolean[numVerts];

        Queue<Integer> cola = new LinkedList<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.println("Recorrido en anchura:");

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            System.out.print(verts[actual].nombre + " ");

            for (int i = 0; i < numVerts; i++) {

                if (matAd[actual][i] == 1 &&
                    !visitado[i]) {

                    visitado[i] = true;
                    cola.add(i);
                }
            }
        }

        System.out.println();
    }

    // Recorrido en profundidad DFS
    public void profundidad(int inicio) {

        if (inicio < 0 || inicio >= numVerts) {
            System.out.println("Vertice no valido.");
            return;
        }

        boolean[] visitado = new boolean[numVerts];

        System.out.println("Recorrido en profundidad:");

        profundidadRecursiva(inicio, visitado);

        System.out.println();
    }

    private void profundidadRecursiva(
            int actual, boolean[] visitado) {

        visitado[actual] = true;

        System.out.print(verts[actual].nombre + " ");

        for (int i = 0; i < numVerts; i++) {

            if (matAd[actual][i] == 1 &&
                !visitado[i]) {

                profundidadRecursiva(i, visitado);
            }
        }
    }
}


// CLASE ARCO
// ==========================================

class Arco {

    int destino;
    double peso;

    public Arco(int d) {
        destino = d;
    }

    public Arco(int d, double p) {
        this(d);
        peso = p;
    }

    public int getDestino() {
        return destino;
    }

    public boolean equals(Object n) {

        if (!(n instanceof Arco)) {
            return false;
        }

        Arco a = (Arco) n;

        return destino == a.destino;
    }
}


// CLASE VERTICE ADYACENTE
// ==========================================

class VerticeAdy {

    Vertice vertice;
    ArrayList<Arco> listaAdy;

    public VerticeAdy(String nombre, int numero) {

        vertice = new Vertice(nombre);
        vertice.asigVert(numero);

        listaAdy = new ArrayList<>();
    }

}

// ==========================================
// GRAFO MEDIANTE LISTAS DE ADYACENCIA
// ==========================================

class GrafoAdcia {

    int numVerts;
    static int maxVerts = 20;

    VerticeAdy[] tablAdc;

    public GrafoAdcia() {
        this(maxVerts);
    }

    public GrafoAdcia(int mx) {

        tablAdc = new VerticeAdy[mx];

        numVerts = 0;
    }

    // Buscar vertice
    public int numVertice(String nombre) {

        for (int i = 0; i < numVerts; i++) {

            if (tablAdc[i].vertice.nombre.equals(nombre)) {
                return i;
            }
        }

        return -1;
    }

    // Agregar vertice
    public void nuevoVertice(String nombre) {

        if (numVerts >= tablAdc.length) {
            System.out.println("El grafo esta lleno.");
            return;
        }

        if (numVertice(nombre) == -1) {

            tablAdc[numVerts] =
                new VerticeAdy(nombre, numVerts);

            numVerts++;

            System.out.println("Vertice agregado.");

        } else {
            System.out.println("El vertice ya existe.");
        }
    }

    // Agregar arco
    public void nuevoArco(String a, String b)
            throws Exception {

        int origen = numVertice(a);
        int destino = numVertice(b);

        if (origen < 0 || destino < 0) {
            throw new Exception("Vertice no existe.");
        }

        if (!adyacente(origen, destino)) {

            tablAdc[origen].listaAdy.add(
                new Arco(destino, 1.0)
            );

            System.out.println("Arco agregado.");

        } else {
            System.out.println("El arco ya existe.");
        }
    }

    // Comprobar adyacencia
    public boolean adyacente(int origen, int destino)
            throws Exception {

        if (origen < 0 || destino < 0 ||
            origen >= numVerts || destino >= numVerts) {
            throw new Exception("Vertice no existe.");
        }

        for (Arco a : tablAdc[origen].listaAdy) {

            if (a.getDestino() == destino) {
                return true;
            }
        }

        return false;
    }

    // Eliminar arco
    public void eliminarArco(int origen, int destino)
            throws Exception {

        if (origen < 0 || destino < 0 ||
            origen >= numVerts || destino >= numVerts) {
            throw new Exception("Vertice no existe.");
        }

        boolean eliminado = false;

        for (int i = 0;
             i < tablAdc[origen].listaAdy.size(); i++) {

            if (tablAdc[origen].listaAdy.get(i)
                    .getDestino() == destino) {

                tablAdc[origen].listaAdy.remove(i);
                eliminado = true;
                break;
            }
        }

        if (eliminado) {
            System.out.println("Arco eliminado.");
        } else {
            System.out.println("El arco no existe.");
        }
    }

    // Mostrar listas
    public void mostrar() {

        System.out.println("\nLISTAS DE ADYACENCIA");

        for (int i = 0; i < numVerts; i++) {

            System.out.print(
                tablAdc[i].vertice.nombre + " -> "
            );

            for (Arco a : tablAdc[i].listaAdy) {

                int destino = a.getDestino();

                System.out.print(
                    tablAdc[destino].vertice.nombre + " "
                );
            }

            System.out.println();
        }
    }

    // Recorrido en anchura BFS
    public void anchura(int inicio) {

        if (inicio < 0 || inicio >= numVerts) {
            System.out.println("Vertice no valido.");
            return;
        }

        boolean[] visitado = new boolean[numVerts];

        Queue<Integer> cola = new LinkedList<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.println("Recorrido en anchura:");

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            System.out.print(
                tablAdc[actual].vertice.nombre + " "
            );

            for (Arco a : tablAdc[actual].listaAdy) {

                int vecino = a.getDestino();

                if (!visitado[vecino]) {

                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }

        System.out.println();
    }

    // Recorrido en profundidad DFS
    public void profundidad(int inicio) {

        if (inicio < 0 || inicio >= numVerts) {
            System.out.println("Vertice no valido.");
            return;
        }

        boolean[] visitado = new boolean[numVerts];

        System.out.println("Recorrido en profundidad:");

        profundidadRecursiva(inicio, visitado);

        System.out.println();
    }

    private void profundidadRecursiva(
            int actual, boolean[] visitado) {

        visitado[actual] = true;

        System.out.print(
            tablAdc[actual].vertice.nombre + " "
        );

        for (Arco a : tablAdc[actual].listaAdy) {

            int vecino = a.getDestino();

            if (!visitado[vecino]) {
                profundidadRecursiva(vecino, visitado);
            }
        }
    }

}

	public class PruebaGrafos {
	public static void main(String [] args) {
		 Scanner sc = new Scanner(System.in);

	        GrafoMatriz matriz = new GrafoMatriz();
	        GrafoAdcia listas = new GrafoAdcia();

	        int opcion;
	        int tipo = 0;

	        do {

	            System.out.println("\n===== TDA GRAFOS =====");
	            System.out.println("1. Matriz de adyacencia");
	            System.out.println("2. Listas de adyacencia");
	            System.out.println("0. Salir");
	            System.out.print("Selecciona: ");

	            opcion = sc.nextInt();

	            if (opcion == 1 || opcion == 2) {

	                tipo = opcion;

	                int subopcion;

	                do {

	                    System.out.println("\n===== OPERACIONES =====");
	                    System.out.println("1. Agregar vertice");
	                    System.out.println("2. Agregar arco");
	                    System.out.println("3. Eliminar arco");
	                    System.out.println("4. Comprobar adyacencia");
	                    System.out.println("5. Mostrar grafo");
	                    System.out.println("6. Recorrido en anchura");
	                    System.out.println("7. Recorrido en profundidad");
	                    System.out.println("0. Regresar");
	                    System.out.print("Selecciona: ");

	                    subopcion = sc.nextInt();

	                    String a, b;
	                    int origen, destino;

	                    try {

	                        switch (subopcion) {

	                            case 1:

	                                System.out.print("Nombre del vertice: ");
	                                a = sc.next();

	                                if (tipo == 1) {
	                                    matriz.nuevoVertice(a);
	                                } else {
	                                    listas.nuevoVertice(a);
	                                }

	                                break;

	                            case 2:

	                                System.out.print("Vertice origen: ");
	                                a = sc.next();

	                                System.out.print("Vertice destino: ");
	                                b = sc.next();

	                                if (tipo == 1) {
	                                    matriz.nuevoArco(a, b);
	                                } else {
	                                    listas.nuevoArco(a, b);
	                                }

	                                break;

	                            case 3:

	                                System.out.print("Numero de origen: ");
	                                origen = sc.nextInt();

	                                System.out.print("Numero de destino: ");
	                                destino = sc.nextInt();

	                                if (tipo == 1) {
	                                    matriz.eliminarArco(origen, destino);
	                                } else {
	                                    listas.eliminarArco(origen, destino);
	                                }

	                                break;

	                            case 4:

	                                System.out.print("Vertice origen: ");
	                                a = sc.next();

	                                System.out.print("Vertice destino: ");
	                                b = sc.next();

	                                if (tipo == 1) {

	                                    System.out.println(
	                                        matriz.adyacente(a, b)
	                                        ? "Si existe conexion."
	                                        : "No existe conexion."
	                                    );

	                                } else {

	                                    origen = listas.numVertice(a);
	                                    destino = listas.numVertice(b);

	                                    if (listas.adyacente(origen, destino)) {
	                                        System.out.println("Si existe conexion.");
	                                    } else {
	                                        System.out.println("No existe conexion.");
	                                    }
	                                }

	                                break;

	                            case 5:

	                                if (tipo == 1) {
	                                    matriz.mostrar();
	                                } else {
	                                    listas.mostrar();
	                                }

	                                break;

	                            case 6:

	                                System.out.print("Numero del vertice inicial: ");
	                                origen = sc.nextInt();

	                                if (tipo == 1) {
	                                    matriz.anchura(origen);
	                                } else {
	                                    listas.anchura(origen);
	                                }

	                                break;

	                            case 7:

	                                System.out.print("Numero del vertice inicial: ");
	                                origen = sc.nextInt();

	                                if (tipo == 1) {
	                                    matriz.profundidad(origen);
	                                } else {
	                                    listas.profundidad(origen);
	                                }

	                                break;

	                            case 0:
	                                System.out.println("Regresando...");
	                                break;

	                            default:
	                                System.out.println("Opcion incorrecta.");
	                        }

	                    } catch (Exception e) {

	                        System.out.println("Error: " + e.getMessage());

	                    }

	                } while (subopcion != 0);

	            } else if (opcion != 0) {

	                System.out.println("Opcion incorrecta.");
	            }

	        } while (opcion != 0);

	        System.out.println("Programa terminado.");

	       
	    }
	
	}
	
		
