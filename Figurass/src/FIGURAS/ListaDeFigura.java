
package FIGURAS;

import java.util.ArrayList;

public class ListaDeFigura {
    private ArrayList<Figura> lista;

    public ArrayList<Figura> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Figura> lista) {
        this.lista = lista;
    }    

    public ListaDeFigura() {
        lista = new ArrayList<>();
    }
    
    public void agregarMedico (Figura figura){
        lista.add(figura);
    }

    public ArrayList<Figura> obtenerFigura(){
        return lista;
    }
}
