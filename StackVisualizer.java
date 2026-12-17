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
     // Constructor
    public StackVisualizer(){
        System.out.println("Stack Initialize");
        System.out.println("Stack Capacity : " + capacity);
        System.out.println("Initial top : " + top);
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
    }
}