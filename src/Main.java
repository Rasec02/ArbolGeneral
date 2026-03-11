public class Main {

    public static void main(String[] args) {
        ArbolGeneral arbol = new ArbolGeneral("1");

        // Nivel 1
        NodoGeneral B = new NodoGeneral("2");
        NodoGeneral C = new NodoGeneral("3");
        NodoGeneral D = new NodoGeneral("4");

        arbol.getRaiz().agregarHijo(B);
        arbol.getRaiz().agregarHijo(C);
        arbol.getRaiz().agregarHijo(D);

        // Nivel 2
        NodoGeneral E = new NodoGeneral("5");
        NodoGeneral F = new NodoGeneral("6");
        NodoGeneral G = new NodoGeneral("7");
        NodoGeneral H = new NodoGeneral("8");

        B.agregarHijo(E);
        B.agregarHijo(F);
        D.agregarHijo(G);
        D.agregarHijo(H);

        // Nivel 3 y 4
        NodoGeneral I = new NodoGeneral("9");
        NodoGeneral J = new NodoGeneral("10");

        F.agregarHijo(I);
        I.agregarHijo(J);

        System.out.println("Recorrido BFS: " + arbol.recorridoBFS());
        System.out.println("Recorrido DFS: " + arbol.recorridoDFS());

    }
}
