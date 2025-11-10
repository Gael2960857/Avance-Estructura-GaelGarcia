package avanceproyectoestructuragaelgarcia;
public class Queue<Generico>{
    private ListaLigada newqueue = new ListaLigada<Generico>();
    private int size = 0;
    public void enqueue(Object dato){
     newqueue.addAtFirst(dato);
     size++;
    }
public Object dequeue() {
    if (newqueue.getCabeza() == null) {
        System.out.println("La cola está vacía. No se puede eliminar.");
        return null;
    }
    
    Object datoEliminado = newqueue.deleteByPosition(size - 1); 
    size--;
    return datoEliminado;
}
    
        public void display() {
            newqueue.display();
    }

    public Object peek(){
        Object result;
        result = newqueue.getDatabyPosition(0);
        return result;
    }
    
    public Object getDatabyPosition(int posicion){
        return newqueue.getDatabyPosition(posicion);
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
}
