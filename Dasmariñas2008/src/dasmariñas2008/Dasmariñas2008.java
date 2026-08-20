/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dasmariñas2008;

import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author student
 */
public class Dasmariñas2008 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input=new Scanner(System.in);
        
        System.out.println("Please type out the angle.");
        double angle=input.nextDouble();
        double radians = (Math.toRadians(angle));
        
        int choice=input.nextInt();
        
        
            System.out.println("What trigo?");
            System.out.println("1. Sine");
            System.out.println("2. Cosine");
            System.out.println("3. Tangent");
            System.out.println("4. All trigo");

                switch (choice) {
                    case 1:
                        System.out.println(Math.sin(radians));
                            break;
                    case 2:
                        System.out.println(Math.cos(radians));
                            break;
                    case 3:
                        System.out.println(Math.tan(radians));
                            break;
                    case 4:
                        System.out.println(Math.sin(radians));
                        System.out.println(Math.cos(radians));
                        System.out.println(Math.tan(radians));
                            break;
                    default:
                        System.out.println("Invalid");
                            break;
            }
    
    }
}