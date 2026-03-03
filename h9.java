import java.util.Scanner;
public class h9 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int vcnt = 0;
        int ccnt = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z')
            {
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                {
                    vcnt++;
                }
                else
                {
                    ccnt++;
                }
            }
        }
        System.out.println("Number of vowels " + vcnt);
        System.out.println("Number of consonent " + ccnt);
    }
}
