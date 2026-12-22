import java.util.*;

public class W5D2T1C_A_Count_Even_Odd_Two_Pointer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int[] arr = sc.nextInt();
        }
        int i = 0;
        int j = n-1;
        int even = 0;
        int odd = 0;
        while (i <=j) {
            if (arr[i]%2 == 0) 
                even++;
            else 
                odd++;
                if(i !=j){
                    if(arr[j]%2 == 2)
                    even++;
                    odd++;
                }
                i++;
                j--;
            
            }
            System.out.println(even+ " " +odd );
        }
}
