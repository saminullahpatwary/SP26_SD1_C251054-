import java.util.Scanner;
public class h8 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String orgin = str; 
        String reverse = "";
        for(int i = orgin.length() - 1; i >= 0; i--)
        {
            reverse += orgin.charAt(i);
        }

        if(orgin.equals(reverse))
        {
            System.out.println(str + " is a palindrome");
        }
        else
        {
            System.out.println(str + " is not a palindrome");
        }
    }
}
