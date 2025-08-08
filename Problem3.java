import java.util.*;
class Problem3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%2==0){
            for(int i=0;i<n-1;i++){
                System.out.print(2*i+1);
                if(i<n-1) System.out.print(",");
            }
        }else{
            for(int i=0;i<n;i++){
                System.out.print(2*i+1);
                if(i<n-1) System.out.print(",");
            }
        }
        sc.close();
    }
}


// class Problem3 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int a=(n%2==)?n-1:n;
//         for(int i=0;i<a;i++){
//         System.out.print(2*i+1);
//         if(i<a-1) System.out.print(", ");
//         }
//         sc.close();
//     }
// }
