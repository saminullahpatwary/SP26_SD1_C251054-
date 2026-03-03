import java.util.Scanner;
public class h10 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String upper = str.toUpperCase();
        String lower = str.toLowerCase();

        System.out.println("Upeer case " + upper);
        System.out.println("Lower case " + lower);
    }
}
