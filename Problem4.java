import java.util.HashMap;
import java.util.Map;
class Problem4 {
    public static void main(String[] args) {
        int c=0;
        int[] inp={1,2,8,9,12,46,76,82,15,20,30};
        Map<Integer,Integer> res=new HashMap<>();
        for(int i=1;i<=9;i++){
            for(int num:inp){
               if(num%i==0) c++;
            }
            res.put(i,c);
        }
        System.out.println(res);
    }
}
