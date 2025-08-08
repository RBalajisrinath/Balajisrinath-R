import java.util.*;
class Calculator{
    double a,b;
    Calculator(double a,double b){
        this.a=a;
        this.b=b;
    }
    double add() {return a+b;}
    double substract() {return a-b;}
    double multiply() {return a*b;}
    double divide() {
        if(b==0) System.out.println("Error");
        return a/b;
    }
    double calculate(String oper){
        switch(oper.toLowerCase()){
            case "add": return add();
            case "substract": return substract();
            case "multiply": return multiply();
            case "divide": return divide();
            default: System.out.println("Invalid operand");
            return 0;
        }
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        sc.nextLine();
        String oper=sc.next();
        Calculator cal=new Calculator(a, b);
        double res=cal.calculate(oper);
        System.out.println(res);
        sc.close();
    }
}