package listaGenerica;

import nodo.Nodo;

public class ListaGenerica<T extends Comparable<T>> {
    private Nodo<T> cabeza;

    public ListaGenerica() {
        this.cabeza = null;
    }

    public void insertarDato(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public void insertarAlFinal(T dato) {
        Nodo<T> nodoNuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nodoNuevo;
            return;
        }
        Nodo<T> actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nodoNuevo;
    }

    public void insertarSegundoDato(T dato) {
        if (cabeza == null || cabeza.siguiente == null) {
            return;
        }
        Nodo<T> nodoNuevo = new Nodo<>(dato);
        nodoNuevo.siguiente = cabeza.siguiente;
        cabeza.siguiente = nodoNuevo;
    }

    public void insertarEnAnteultimaPosicion(T dato){
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        if (cabeza == null || cabeza.siguiente == null) {
            insertarAlFinal(dato);
            return;
        }
        Nodo<T> actual = cabeza;
        while( actual.siguiente.siguiente !=null ){
            actual = actual.siguiente;
        }
        nuevoNodo.siguiente = actual.siguiente;
        actual.siguiente = nuevoNodo;
    }

    public void borrarPrimero(){
        if(cabeza != null){
            cabeza = cabeza.siguiente;
        }
    }

    public void borrarSegunodNodo(){
        if(cabeza.siguiente==null &&  cabeza.siguiente != null){
            cabeza.siguiente = cabeza.siguiente.siguiente;
        }
    }

    public void borrarUltimo(){
        if(cabeza == null){
            return;
        }
        if(cabeza.siguiente == null){
            cabeza =null;
            return;
        }

        Nodo<T> actual = cabeza;
        while (actual.siguiente.siguiente !=null){
            actual = actual.siguiente;
        }
        actual.siguiente = null;
    }

    public void borrarMayor(){
        if(cabeza == null){
            return;
        }
        Nodo<T> actual = cabeza;
        Nodo<T> mayor = cabeza;
        Nodo<T> anterioMayor = null;
        Nodo<T> anterior = null;

        while(actual != null){
            if(actual.dato.compareTo(mayor.dato)>0){
                mayor = actual;
                anterioMayor = anterior;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        if(mayor == cabeza){
            cabeza = cabeza.siguiente;
        }else if(anterioMayor != null){
            anterioMayor.siguiente = mayor.siguiente;
        }
    }

    public void mostra(){
        Nodo<T> actual = cabeza;
        while (actual != null){
            System.out.print(actual.dato + "->");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

}
