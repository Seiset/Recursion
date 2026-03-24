public class Main {
    public static int input(int n){
        if(n<10){
            System.out.println(n);

        }
        else{
           input(n/10);
            System.out.println(n%10);



        }
    return n;
    }
    static void main(String[] args) {
        System.out.println(input(5481));

    }
}

