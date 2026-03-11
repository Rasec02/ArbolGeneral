import java.util.*;

public class ArbolGeneral {

    private NodoGeneral raiz;

    public ArbolGeneral(String valorRaiz) {
        this.raiz = new NodoGeneral(valorRaiz);
    }

    public NodoGeneral getRaiz() {
        return raiz;
    }

    public List<String> recorridoBFS() {

        List<String> resultado = new ArrayList<>();
        Queue<NodoGeneral> cola = new LinkedList<>();

        cola.add(raiz);

        while (!cola.isEmpty()) {
            NodoGeneral actual = cola.poll();
            resultado.add(actual.getValor());

            for (NodoGeneral hijo : actual.getHijos()) {
                cola.add(hijo);
            }
        }

        return resultado;
    }

    public List<String> recorridoDFS() {

        List<String> resultado = new ArrayList<>();
        dfsRecursivo(raiz, resultado);
        return resultado;
    }

    private void dfsRecursivo(NodoGeneral nodo, List<String> resultado) {

        resultado.add(nodo.getValor());

        for (NodoGeneral hijo : nodo.getHijos()) {
            dfsRecursivo(hijo, resultado);
        }
    }

    public NodoGeneral buscar(String valor) {
        return buscarRecursivo(raiz, valor);
    }

    private NodoGeneral buscarRecursivo(NodoGeneral nodo, String valor) {

        if (nodo.getValor().equals(valor)) {
            return nodo;
        }

        for (NodoGeneral hijo : nodo.getHijos()) {
            NodoGeneral encontrado = buscarRecursivo(hijo, valor);
            if (encontrado != null) {
                return encontrado;
            }
        }

        return null;
    }
}