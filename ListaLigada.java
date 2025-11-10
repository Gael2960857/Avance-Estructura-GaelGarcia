package avanceproyectoestructuragaelgarcia;
public class ListaLigada<Generico>{
    private int size = 0;
    private class Nodo<Generico> {
        Generico dato;
        Nodo siguiente;

        Nodo(Generico dato) {
        this.dato = dato;
        this.siguiente = null;
            }
        }
    private Nodo cabeza; // referencia al primer nodo
    private Nodo nuevo;
    
    public ListaLigada() {
        cabeza = null; // lista vacía
            }
    public void add(Generico dato) {
        nuevo = new Nodo(dato);
        if (cabeza == null) {
        cabeza = nuevo;
        size++;
    } else {
        Nodo temp = cabeza;
        while (temp.siguiente != null) {
        temp = temp.siguiente;
        }
    temp.siguiente = nuevo;
        }
    size++;
        }
    
    public void addAtFirst(Generico dato){
        nuevo = new Nodo(dato);
        if (cabeza == null) {
        cabeza = nuevo;
        size++;
    } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            size++;
        }
    }
    
    public void delete(Generico dato) {
        if (cabeza == null) {
        System.out.println("La lista esta vacia.");
        return;
        }
        if (cabeza.dato == dato) {
            cabeza = cabeza.siguiente;
            size--;
            return;
        }
        Nodo temp = cabeza;
        while (temp.siguiente != null && temp.siguiente.dato != dato) {
            temp = temp.siguiente;
            }
        if (temp.siguiente == null) {
            } else {
            temp.siguiente = temp.siguiente.siguiente;
            size--;
            }
    }

    public void removeFirst() {
        if (cabeza == null) {
            System.out.println("La lista está vacía. No se puede eliminar.");
            return;
        }
        Object datoEliminado = cabeza.dato;
        cabeza = cabeza.siguiente;
        size--;
}
    
    public Object deleteByPosition(int posicion) {
        Object datoEliminado;
        if (cabeza == null) {
            return null;
        }
        if (posicion == 0) {
            datoEliminado = cabeza.dato;
            cabeza = cabeza.siguiente;
            size--;
            return datoEliminado;
        }
        Nodo temp = cabeza;
        for (int i = 0; temp != null && i < posicion - 1; i++) {
            temp = temp.siguiente;
        }
        if (temp == null || temp.siguiente == null) {
            System.out.println("La posicion " + posicion + " no existe.");
            return null;
        }
        datoEliminado = temp.siguiente.dato;
        temp.siguiente = temp.siguiente.siguiente;
        size--;
        return datoEliminado;
    }
    public void display() {
        if (cabeza == null) {
            System.out.println("La lista esta vacia.");
            return;
        }
        Nodo temp = cabeza;
        System.out.println("Lista: ");
        while (temp != null) {
            System.out.println(temp.dato + " -> ");
            temp = temp.siguiente;
        }
    }
    
    public Nodo peek(){
        System.out.println(cabeza);
        return cabeza;
    }

    public Object getDatabyPosition(int posicion){
        if (posicion < 0 || posicion >= size) {
            return null; 
        }
        Nodo temp = cabeza;
        for (int i = 0; i < posicion; i++) {
            temp = temp.siguiente;
        }

        if (temp == null){
            return null;
        }else{
        return temp.dato;
        }
    }
    
    public boolean setDatabyPosition(int posicion, Generico nuevoDato) {
        if (posicion < 0 || posicion >= size) {
            System.out.println("Error: Posición " + posicion + " fuera de rango.");
            return false;
        }

        if (cabeza == null) {
            System.out.println("Error: La lista está vacía.");
            return false;
        }

        // Caso especial para la posición 0 (cabeza)
        if (posicion == 0) {
            cabeza.dato = nuevoDato;
            return true;
        }

        // Recorrer la lista hasta la posición
        Nodo temp = cabeza;
        for (int i = 0; i < posicion; i++) {
            // En cada paso, temp apunta al siguiente nodo
            temp = temp.siguiente; 
        }

        // En este punto, temp está en la posición correcta
        temp.dato = nuevoDato;
        return true;
    }
    
    public Boolean isEmpty(){
        if(size!=0)
            return false;
        else
            return true;
    }
    
    public int getSize(){
        return size;
    }
    // Gets y Sets:
    
    public Nodo getCabeza() {
        return cabeza;
    }

    public void setCabeza(Nodo cabeza) {
        this.cabeza = cabeza;
    }
    
    public Object getCabezaDato() {
        return cabeza.dato;
    }
    
    public Nodo getCabezaSiguiente() {
        return cabeza.siguiente;
    }
    
    public Nodo getNodoNuevo(){
        return nuevo;
    }
}
