public class App {
    static int fibonacci(int n){
        if (n <= 1 ) return n;
        return fibonacci(n-1) + fibonacci(n-2);
    }
    public static void main(String[] args) throws Exception {
        int numero = 8; 
        for(int i = 0; i <= 8; i++){
            System.out.println(fibonacci(i));
        }

    } 
}
