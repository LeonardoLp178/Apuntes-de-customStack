import java.util.Arrays;

public class ArrayStack <T> implements MyStack<T>{

    private Object [] data;
    private int top;

    public ArrayStack(){ //constructor 1,es invoca al constructor 2 pasandole 10
        this(10); 
    }
    public ArrayStack(int initialCapacity){ //constructor 2,inicializa el arreglo

        this.data = new Object[initialCapacity];
    }

    @Override
    public void push(T value) {
        //top value 0
        this.data[top++]=value;
        //top vale top+1
    }

    @SuppressWarnings("unchecked")
    @Override
    public T pop() {
        if(isEmpty()){
            System.out.println("No hay elementos en stack");
            return null;
        }
        T value = (T) data[--top]; //obteniendo el ultimo elemento de la stack
        data[top]=null;
        return value;
    }

    @Override
    public T peek() {
        if(isEmpty()){
            System.out.println("La pila esta vacia, no puedes obtener ningun elemento");
            return null;
        }
        return (T) data[top];
    }

    @Override
    public boolean isEmpty() {
        return top==0;
    }

    @Override
    public int size() {
        return top; 
    }

    @Override
    public void clear() {
        for (int i = 0; i < top; i++) {
            data[i] = null;
        }
        top = 0;
    }

    public void addCapacity(){
        if(top==data.length){ //si el arreglo esta lleno, vamos a aumentar la capacidad
            int newCap=data.length*2;
            //vamos a crear un nuevo arreglo y pasarle los datos que estan actualmente al nuevo
            data= Arrays.copyOf(data, newCap);
        }
    }

    @Override
    public void printStack() {
        if (isEmpty()) {
            System.out.println("La pila esta vacia,no puedes obtener ningun elemento");
            return;
        }
        System.out.println("Elementos en la pila: ");
        for (int i = top -1; i >= 0; i--) {
            System.out.println(data[i] + " ");
        }
        System.out.println();
    }
}