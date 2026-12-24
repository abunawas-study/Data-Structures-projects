import java.util.Scanner;

public class StackApp {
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
                    if(stack.push(value)){
                        System.out.println(value + " Inserted into stack");
                    }else{
                        System.out.println("Stack Overflow Cannot insert another value");
                    }
                        
                    break;
                case 2:
                    int poppedValue = stack.pop();
                   if(poppedValue == -1){
                    System.out.println("Stack Underflow");
                   }else{
                    System.out.println("Popped value: " + poppedValue);
                   }
                    break;
                case 3:
                    int peekValue = stack.peek();
                    if(peekValue == -1){
                        System.out.println("Stack is empty");
                    }else{
                        System.out.println("Top value: " + peekValue);
                    }
                    break;
                case 4:
                    int[] displayValue = stack.display();
                    if(displayValue.length == 0){
                        System.out.print("Stack is empty");
                    }else{
                        System.out.print("Stack elements: ");
                         for(int i = displayValue.length - 1; i >= 0; i--){
                            System.out.print( +displayValue[i] + " ");
                        }
                        System.out.println();
                    }
                    break;
                case 5:
                    System.out.println("Is stack empty? " + stack.isEmpty());
                    break;
                case 6:
                    System.out.println("Is stack full? " + stack.isFull());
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
}
