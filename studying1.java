import java.util.Scanner;

public class studying1 {

    public static int add(int a, int b){
        return a + b;
    }
    public static void main(String[] args){
        System.out.println("\nHello, World!");
        System.out.println(add(5, 3));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");
        sc.close();
    }
}
