public class Task2 {
    public static int Findsum(int[] arr,int n){
        if(n<=0){
            return 0;
        }
        else{
            return arr[n-1]+ Findsum(arr,n-1);
        }
    }

    static void main(String[] args) {
        int[] arr={3,2,4,1};
        int n=arr.length;

        double TotalSum = Findsum(arr, n);
        double average=TotalSum/n;
        System.out.println(average);
    }
}
