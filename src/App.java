public class App {
    public static void main(String[] args) throws Exception {

        ArrayStack<Integer> myStack= new ArrayStack<>();
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);
        
        System.out.println("Despues de agregar elementos:");
        myStack.printStack();

        myStack.pop();

        System.out.println("DAespues de quitar un elemento:");
        myStack.printStack();
    }
}
