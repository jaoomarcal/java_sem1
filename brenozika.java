public class brenozika {
    static int x = 0;
    public static void main(String[] args) {
          for(int i = 0; i<1000; i++){
            if ((i % 2 == 0) && (i % 5 == 0) && (i % 7 == 0)){
                x = x + i;
                
                System.out.println(i);
            }
        }
        System.out.println(x);
    
}
}
