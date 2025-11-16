class main {
     
    public static boolean powerOfTwo(int n){
      
          if(n == 1){
           return true;
          } 
          else if((n % 2 != 0) || n<1){
            return false;
          }

          return powerOfTwo(n/2);
    }

    public static void main(String[] args) {
        int n = 2;

        System.out.println(powerOfTwo(n));
    }
}