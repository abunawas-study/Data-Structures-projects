import java.util.Scanner;
public class StackVisualizer {
    // Stack implementation using an array
    // Maximum number of elements
    private int capacity = 5;
    //Array to store the elements
    private int array[] = new int[capacity];
    //To track the top element
    private int top = -1;
   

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
    /*  
    public int pop(int value){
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

    //Implementing the peek operation
    public int peek(){
        if(top == -1){
            System.out.println("Peek: Stack is empty");
            return -1;
        }else{
            int peekValue = array[top];
            System.out.println(peekValue + " is at the top of the stack");
            return peekValue;

        }
    }

    //implementing the isEmpty operation & isFull operation
    public boolean isEmpty(){
        if(top == -1){
            System.out.println("isEmpty: Stack is empty");
            return true;
        }else{
            return false;
        }
    }

    public boolean isFull(){
        if(top == capacity -1){
            System.out.println("isFull: Stack is full");
            return true;
        }else{
            return false;
        }
    }

    //Implementing the display operation to visualize the stack
    public void display(){
        if(top == -1){
            System.out.println("Display: Stack is empty");
        }else{
            System.out.println("Stack elements are: ");
            for(int i = top; i >= 0; i--){
                System.out.println(array[i]);
            }
        }
    }


    //Constructor to initialize the stack
    public StackVisualizer(){
        System.out.println("Stack Initialize");
        System.out.println("Stack Capacity: " + capacity);
        System.out.println("Initial top: " + top);
    }

    //Implementing the user interaction to visualize the stack operations

    
    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
    
        StackVisualizer stack = new StackVisualizer();
    
        int choice;
    
        do {
    
            System.out.println("\n========== STACK VISUALIZER ==========");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Check if Empty");
            System.out.println("6. Check if Full");
            System.out.println("7. Exit");
    
            System.out.print("Enter your choice: ");
            // Validate user input to ensure it's an integer
            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                input.next(); // Clear the invalid input
                System.out.print("Enter your choice: ");
                
            }
            choice = input.nextInt();
    
            switch (choice) {
    
               case 1:
                    System.out.print("Enter value to push: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input. Please enter an integer value.");
                        input.next(); // Clear the invalid input
                        System.out.print("Enter value to push: ");
                    }
                    int value = input.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.peek();
                    break;
                case 4:
                    stack.display();
                    break;
                case 5:
                    stack.isEmpty();
                    break;
                case 6:
                    stack.isFull();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
    
            }
    
        } while (choice != 7);
    
        input.close();
    }
    

   /*  public static void main(String[] args) {
        StackVisualizer stack = new StackVisualizer();

        /*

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

       /* stack.pop(50);
        stack.pop(40);
        stack.pop(30);
        stack.pop(20);
        stack.pop(10);
        //Trying to pop an element from the stack to trigger stack underflow
        //The stack is empty now, so the next value will trigger the underflow
        stack.pop(0); */ 

        //Peeking at the top element

        /* 

        stack.peek();


        //Checking if the stack is empty
        stack.isEmpty();
        //Checking if the stack is full
        stack.isFull();

        //Displaying the stack elements
        stack.display();

     

    stack.push(10);
    stack.push(20);
    stack.push(30);

    stack.display();

    stack.peek();

    stack.pop();

    stack.display();

    System.out.println("Is Empty: " + stack.isEmpty());
    System.out.println("Is Full: " + stack.isFull()); 

       
    }*/
} 