
import java.util.Stack;

public class Stackk {
    public static void main(String [] args){ 
        //String expresion.toCharArray();
        Stack <Character> pila = new Stack <>();
        String t = "(5+9(";
        //Integer abre;
        for (char c: t.toCharArray()){
            if (c == '('){
                pila.push(c);
            }        
        }
        for (char c: t.toCharArray()){
            if (c == ')'){
                pila.pop();
            }        
        }
        esBalanceada(pila);
        
    }
    public static boolean esBalanceada(Stack pila){
            if (pila.size() == 0){
                return true;
            }else {
                return false;
            }

    }
    /*public static void esBalanceda2(int a, int b) {
        if (a != b){
            System.out.println("no esta balanceada");
        }     
    }
    public static void esBalanceda(Stack pila) {
        if (pila.size() % 2 != 0){
            System.out.println("no esta balanceada");
        }     
    }*/
   
}
