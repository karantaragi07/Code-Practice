import java.util.*;
public class CountEvenAndOddElement
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i=0;i<n;i++){
		    arr[i] = sc.nextInt();
		}
		
		int even=0;
		int odd=0;
		
		for(int i=0;i<arr.length;i++){
		    if(arr[i]%2==0){
		        even+=1;
		    }
		    else{
		        odd+=1;
		    }
		}
		
		System.out.println(even);
		System.out.println(odd);
		
	}
}
