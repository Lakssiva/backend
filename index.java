//codeforces prefix min and suffix max
import java.util.Arrays;
import java.util.Scanner;

public class index
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        int max = arr[0];
        int min = arr[0];
        prefix[0]=1;
        suffix[n-1]=1;
        for (int i = 1; i < n; i++) {
            if(arr[i]>max)
            {
                max = arr[i];
            }

            if(arr[i]<min)
            {
                min = arr[i];
            }

            if(arr[i]<=min)
            {
                prefix[i]=1;
            }
        }
        for(int i=n-2;i>=0;i--)
        {
            if(arr[i]>=max)
            {
                suffix[i]=1;
            }
        }
        for (int i = 0; i < n; i++) {
                if(prefix[i]==1 || suffix[i]==1)
                {
                    suffix[i]=1;
                }
        }
        System.out.println(Arrays.toString(suffix));
    }
}