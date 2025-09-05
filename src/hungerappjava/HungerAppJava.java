/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerappjava;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class HungerAppJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("What is your name?");
        String name = sc.nextLine();
        
        System.out.println("Hi " + name + " what is your favourite " + "meal? ");
        String favMeal = sc.nextLine();
        
        //Priming input gains us entry inside the loop
        System.out.println(name + " are you hungry? ");
        String hungry = sc.nextLine().toLowerCase();
        
        while(hungry.equals("yes")){
            System.out.println("You can take another bite of " + favMeal);
            
            System.out.println(name + " are you still hungry? ");
            hungry = sc.nextLine().toLowerCase();
        }
        
        System.out.println("You are now full");
    }
    
}
