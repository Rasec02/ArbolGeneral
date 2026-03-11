import java.util.ArrayList;
import java.util.List;

public class NodoGeneral {

    private String valor;
    private List<NodoGeneral> hijos;

    public NodoGeneral(String valor) {
        this.valor = valor;
        this.hijos = new ArrayList<>();
    }

    public void agregarHijo(NodoGeneral hijo) {
        hijos.add(hijo);
    }

    public String getValor() {
        return valor;
    }

    public List<NodoGeneral> getHijos() {
        return hijos;
    }
}