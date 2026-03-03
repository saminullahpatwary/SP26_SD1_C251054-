import java.util.Scanner;
public class h6 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        boolean found = false;
        int indx = -1;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] == target)
            {
                found = true;
                indx = i;
                break;
            }
        }

        if(found)
        {
            System.out.println(target + " found at index " + indx);
        }
        else
        {
            System.out.println(target + " is not found in array");
        }

    }
}
