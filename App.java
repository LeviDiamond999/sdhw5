/*
for this one, if you remember, I asked you to come up with a 'reason' for a function and implement it. 
Now you get to do it! yay!!!!!
please go a little more complex than just simple math/simple printing for the function
feel free to google some inspiration though :)
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        canyougo();
    }
    public static void canyougo() {
        Scanner sc = new Scanner(System.in);
        int bar = 21;
        System.out.println("how old are you?");
        int age = sc.nextInt();
        if (bar >= age){
            System.out.println("You can go to the bar");
        }  else if (bar < age){
            System.out.println("You cant go to the bar");     
}
}
}
