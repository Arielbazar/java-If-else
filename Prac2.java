//Practice of multiple function(instance,static,local) and if else statement//
package prac1;

import java.util.*;
public class Prac2 {
    int age; 
    public static void main(String[] args) {
        greetUser();
        Prac2 pr2 = new Prac2();
        pr2.Inputage();
        pr2.ageverify();
                
    }
    public void Inputage(){
        Scanner in = new Scanner (System.in);
        System.out.println("Please input your age: "); 
        age = in.nextInt();
    }
    public void ageverify(){
        if(age>=18){
            System.out.println("you are an adult");
        }else if(age>=13){
            System.out.println("you are an teenager");
        }else if(age>=7){
            System.out.println("you are a kid");
        }else{
            System.out.println("you are child");
        }
    }
    public static void greetUser(){
        System.out.println("Welcome to the Age Verifier!");
        }
}
/*public void ageverify() {
    if (age >= 18) {
        System.out.println("You are an adult.");
    } else if (age >= 13) {
        System.out.println("You are a teenager.");
    } else if (age >= 7) {
        System.out.println("You are a kid.");
    } else {
        System.out.println("You are a child.");
    }
}*/
