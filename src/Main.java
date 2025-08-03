import listaGenerica.ListaGenerica;
import nodo.Nodo;

public class Main {
    public static void main(String[] args) {
        ListaGenerica<String> lista = new ListaGenerica<>();

        lista.insertarDato("Arroz");
        lista.insertarAlFinal("fideo");
        lista.insertarAlFinal("Azucar");
        lista.insertarSegundoDato("Pan");
        lista.insertarEnAnteultimaPosicion("leche");
        lista.mostra();

        lista.borrarPrimero();
        lista.borrarSegunodNodo();
        lista.borrarUltimo();
        lista.borrarMayor();
        lista.mostra();
    }

}