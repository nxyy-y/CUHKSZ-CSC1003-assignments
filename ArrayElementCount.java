import java.util.Scanner;
public class ArrayElementCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            int a = scanner.nextInt();
            arr[i]=a;
        }
        scanner.close();
        int[] bucket = new int[2001];
        for(int i=0;i<n;i++){
            bucket[arr[i]+1000]++;
        }
        for(int i=0;i<2001;i++){
            if(bucket[i]>0){
                System.out.println((i-1000)+":"+bucket[i]);}
        }

    }
}
