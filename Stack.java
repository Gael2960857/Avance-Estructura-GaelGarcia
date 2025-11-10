package avanceproyectoestructuragaelgarcia;
public class Stack<Generico>{
    private ListaLigada nuevostack = new ListaLigada<Generico>();
    private int size = 0;
    public void push(Object dato){
     nuevostack.addAtFirst(dato);
     size++;
    }
    public Object pop() {
        if (nuevostack.getCabeza() == null) {
            System.out.println("La pila está vacía. No se puede eliminar.");
            return null;
        }
        Object datoEliminado = nuevostack.getCabezaDato();
        nuevostack.setCabeza(nuevostack.getCabezaSiguiente());

        size--;
        return datoEliminado;
        }
    
        public void display() {
            nuevostack.display();
    }

    public Object peek(){
        Object result;
        result = nuevostack.getDatabyPosition(0);
        return result;
    }
    
    public Object getDatabyPosition(int posicion){
        return nuevostack.getDatabyPosition(posicion);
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
