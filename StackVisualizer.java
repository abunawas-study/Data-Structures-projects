public class StackVisualizer {
    // Stack implementation using an array
    // Maximum number of elements
    int capacity = 5;
    //Array to store the elements
    int array[] = new int[capacity];
    //To track the top element
    int top = -1;
    // Constructor

    public StackVisualizer(){
        System.out.println("Stack Initialize");
        System.out.println("Stack Capacity" + capacity);
        System.out.println("Initial top" + top);
    }

    public static void main(String[] args) {
        StackVisualizer stack = new StackVisualizer();
    }
}