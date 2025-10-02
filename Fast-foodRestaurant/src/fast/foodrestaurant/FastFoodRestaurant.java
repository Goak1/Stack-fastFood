/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fast.foodrestaurant;

import InputUtils.InputUtils;
import Food.*;

/**
 *
 * @author User
 */
class Stack{
    
    //Attributes
    private final int[] arr;
    private int top;
    private final int capacity;
    
    // Constructor 
    public Stack() {
        capacity = 8;
        arr = new int[capacity];
        top = -1;
    }
    
    // Methods
    
    // push/add elements into the stack 
    // or overwrite the element after the top pointer
    public void push(int x) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow");
        }
        else{
            arr[++top] = x;
            System.out.println(x + " pushed to stack.");
        }
    }
    
    // Move the top pointer to the previous element, 
    // every element after the top is considered garbage and it is not 
    ///considered on the list
    public int pop() {
        if (top == -1) {
            throw new IllegalStateException("Stack Underflow");
        }
        else{
            return arr[top--];
        }
    }
    
    // Returns the value of the element pointed by top
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        else{
            return arr[top];
        }
    }
    
    // Check if the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }
    
    //Display the stack
    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
        }
        else{
            System.out.println("Elements are: \n");
            for (int i = 0; i <=top ; i++) {
            System.out.println(arr[i]);
            }     
        }
    }
}

public class FastFoodRestaurant {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Create InputUtils, gets user's input on the right format
        InputUtils myInput = new InputUtils();

        int size = myInput.askUserForInt("Enter stack size: ");
        
        // Create an Stack object 
        Stack stackList = new Stack();
        
        //Receives user's choice
        int stackChoice = 0;
        
        do {
            stackChoice = myInput.askUserForInt("\n--- Stack Menu ---\n"
                    + "1. Push"
                    + "\n2. Pop"
                    + "\n3. Peek"
                    + "\n4. Check if it is empty"
                    + "\n5. Display Stack"
                    + "\n6. exit");
            
            switch (stackChoice) {
                //push
                case 1:
                    int pushValue = myInput.askUserForInt("\nEnter value to push: ");
                    stackList.push(pushValue);
                    break;
                    
                // pop    
                case 2:
                    int poppedValue = stackList.pop();
                    if (poppedValue != -1) { 
                        System.out.println("Popped: " 
                            + poppedValue);
                    }
                    break;
                // peek
                case 3:
                    int top = stackList.peek();
                    if (top != -1 ) {
                        System.out.println("Top element is: " + top);
                    }
                    break;
                // Check if stack is empty
                case 4:
                    if (stackList.isEmpty()) {
                        System.out.println("Stack is empty");
                    }
                    else{
                        System.out.println("Stack is not empty");
                    }
                    break;
                //Display Stack
                case 5:
                    stackList.display();
                    break;
                case 6:
                    System.out.println("Exiting program.");
                    break;
                // Error message 
                default:
                    System.out.println("Invalid option, try again please\n.");
            }
        }
        while (stackChoice != 6);
        
        
        
        
    }
}
