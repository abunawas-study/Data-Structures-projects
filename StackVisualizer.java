public class StackVisualizer {
    // Stack implementation using an array
    // Maximum number of elements
    int capacity = 5;
    //Array to store the elements
    int array[] = new int[capacity];
    //To track the top element
    int top = -1;
   

    //Implementing the push operation;
    public void push (int value){
        if (top == capacity - 1){
            System.out.println("Stack Overflow");
        }else{
            top++;
            array[top] = value;
            System.out.println(value + " Inserted into stack");
        }
    }

    //Implemeeenting the pop operation 
    // with choosen value to pop
    /*public int pop(int value){
        if (top == -1){
            System.out.println("Stack Underflow");
            return -1;
        }else{
           int poppedValue = array[top];
           top--;
            System.out.println(poppedValue + " Popped from stack");
            return poppedValue;
        }

    } */

    //Implemeeenting the pop operation 
    // with automatically popping the top value
    public int pop(){
        if (top == -1){
            System.out.println("Stack Underflow");
            return -1;
        }else{
           int poppedValue = array[top];
           top--;
            System.out.println(poppedValue + " Popped from stack");
            return poppedValue;
        }

    }
    public StackVisualizer(){
        System.out.println("Stack Initialize");
        System.out.println("Stack Capacity: " + capacity);
        System.out.println("Initial top: " + top);
    }

    public static void main(String[] args) {
        StackVisualizer stack = new StackVisualizer();


        // Pushing elements into the stack
        stack.push(10);
        stack.push( 20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        //Trying to push an element into the stack to trigger stack overflow
        //The stack can only hoold 5 elements, so the next value will trigger the overflow
        stack.push(60);

        //Popping elements from the stack
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        //Trying to pop an element from the stack to trigger stack underflow
        //The stack is empty now, so the next value will trigger the underflow
        stack.pop();
    }
}