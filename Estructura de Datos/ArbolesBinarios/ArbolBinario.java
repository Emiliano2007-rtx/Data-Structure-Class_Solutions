public class ArbolBinario {

    public NodoArbol raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public NodoArbol getRaiz() { return raiz; }

    public boolean Vacio() { return raiz == null; }

    public void agregarNodo(int ID, String NOM, String TEL, String EMAIL, String DIRECCION) {
        NodoArbol nuevo = new NodoArbol(ID, NOM, TEL, EMAIL, DIRECCION, null, null);

        if (Vacio()) {
            raiz = nuevo;
        } else {
            NodoArbol auxiliar = raiz;
            while (true) {
                if (nuevo.getID() < auxiliar.getID()) {
                    if (auxiliar.getIZQUIERDO() == null) { auxiliar.setIZQUIERDO(nuevo); break; }
                    auxiliar = auxiliar.getIZQUIERDO();
                } else if (nuevo.getID() > auxiliar.getID()) {
                    if (auxiliar.getDERECHO() == null) { auxiliar.setDERECHO(nuevo); break; }
                    auxiliar = auxiliar.getDERECHO();
                } else {
                    System.out.println(" El ID " + nuevo.getID() + " ya existe.");
                    break;
                }
            }
        }
    }

    public NodoArbol buscar(int dato) {
        NodoArbol auxiliar = raiz;
        while (auxiliar != null && auxiliar.getID() != dato) {
            if (dato < auxiliar.getID()) auxiliar = auxiliar.getIZQUIERDO();
            else auxiliar = auxiliar.getDERECHO();
        }
        return auxiliar;
    }

    public boolean eliminar(int dato) {
        NodoArbol auxiliar = raiz;
        NodoArbol padre = raiz;
        boolean esHijoIzquierdo = false;

        while (auxiliar != null && auxiliar.getID() != dato) {
            padre = auxiliar;
            if (dato < auxiliar.getID()) { esHijoIzquierdo = true; auxiliar = auxiliar.getIZQUIERDO(); }
            else { esHijoIzquierdo = false; auxiliar = auxiliar.getDERECHO(); }
        }

        if (auxiliar == null) return false;

        if (auxiliar.getIZQUIERDO() == null && auxiliar.getDERECHO() == null) {
            if (auxiliar == raiz) raiz = null;
            else if (esHijoIzquierdo) padre.setIZQUIERDO(null);
            else padre.setDERECHO(null);
        }
        else if (auxiliar.getIZQUIERDO() == null) {
            if (auxiliar == raiz) raiz = auxiliar.getDERECHO();
            else if (esHijoIzquierdo) padre.setIZQUIERDO(auxiliar.getDERECHO());
            else padre.setDERECHO(auxiliar.getDERECHO());
        }
        else if (auxiliar.getDERECHO() == null) {
            if (auxiliar == raiz) raiz = auxiliar.getIZQUIERDO();
            else if (esHijoIzquierdo) padre.setIZQUIERDO(auxiliar.getIZQUIERDO());
            else padre.setDERECHO(auxiliar.getIZQUIERDO());
        }
        else {
            NodoArbol reemplazo = obtenerNodoReemplazo(auxiliar);
            if (auxiliar == raiz) raiz = reemplazo;
            else if (esHijoIzquierdo) padre.setIZQUIERDO(reemplazo);
            else padre.setDERECHO(reemplazo);
            reemplazo.setIZQUIERDO(auxiliar.getIZQUIERDO());
        }
        return true;
    }

    private NodoArbol obtenerNodoReemplazo(NodoArbol nodo) {
        NodoArbol reemplazoPadre = null;
        NodoArbol reemplazo = null;
        NodoArbol auxiliar = nodo.getDERECHO();
        while (auxiliar != null) {
            reemplazoPadre = reemplazo;
            reemplazo = auxiliar;
            auxiliar = auxiliar.getIZQUIERDO();
        }
        if (reemplazo != nodo.getDERECHO()) {
            reemplazoPadre.setIZQUIERDO(reemplazo.getDERECHO());
            reemplazo.setDERECHO(nodo.getDERECHO());
        }
        return reemplazo;
    }

    public int getAltura() { return calcularAltura(raiz); }
    private int calcularAltura(NodoArbol nodo) {
        if (nodo == null) return 0;
        return 1 + Math.max(calcularAltura(nodo.getIZQUIERDO()), calcularAltura(nodo.getDERECHO()));
    }

    public int contarNodos() { return contarRecursivo(raiz); }
    private int contarRecursivo(NodoArbol nodo) {
        if (nodo == null) return 0;
        return 1 + contarRecursivo(nodo.getIZQUIERDO()) + contarRecursivo(nodo.getDERECHO());
    }

    public String inOrden(NodoArbol nodo) {
        StringBuilder sb = new StringBuilder();
        inOrdenRecursivo(nodo, sb);
        return sb.toString();
    }

    private void inOrdenRecursivo(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            inOrdenRecursivo(nodo.getIZQUIERDO(), sb);
            sb.append(nodo.toString()).append("\n\n");
            inOrdenRecursivo(nodo.getDERECHO(), sb);
        }
    }

    public String preOrden(NodoArbol nodo) {
        StringBuilder sb = new StringBuilder();
        preOrdenRecursivo(nodo, sb);
        return sb.toString();
    }

    private void preOrdenRecursivo(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            sb.append(nodo.toString()).append("\n\n");
            preOrdenRecursivo(nodo.getIZQUIERDO(), sb);
            preOrdenRecursivo(nodo.getDERECHO(), sb);
        }
    }

    public String postOrden(NodoArbol nodo) {
        StringBuilder sb = new StringBuilder();
        postOrdenRecursivo(nodo, sb);
        return sb.toString();
    }

    private void postOrdenRecursivo(NodoArbol nodo, StringBuilder sb) {
        if (nodo != null) {
            postOrdenRecursivo(nodo.getIZQUIERDO(), sb);
            postOrdenRecursivo(nodo.getDERECHO(), sb);
            sb.append(nodo.toString()).append("\n\n");
        }
    }
}
