import java.util.Scanner;
public class h5 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] arr = new int[n];
        int evncnt = 0;
        int oddcnt = 0;

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();

            if(arr[i] % 2 == 0)
            {
                evncnt++;
            }
            else
            {
                oddcnt++;
            }
        }
        System.out.println("Number of even number = " + evncnt);
        System.out.println("Number of odd number = " + oddcnt);

    }
}
