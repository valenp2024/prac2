
import java.util.Stack;

public class Stackk {
    public static void main (String [] args){ 
        //String expresion.toCharArray();
        Stack <Character> pila = new Stack <>();
        String t = "(5+9(";
        //Integer abre;
        for (char c: t.toCharArray()){
            if (c == ')' || c == '('){
                pila.push(c);
            }
        }
        esBalanceda(pila);
        Integer a=0;
        Integer b=0;
       for (char c : pila) {
            if (c == ')'){
                System.out.println("no esta balanceada");
            }
            if (c == ')'){
                a++;
            } else {
                b++;
            }
        }
        //()))((
        esBalanceda2(a,b);
        /*Integer i = 0;
        Integer j = 0;
        /*for (char c; i = 0; i++){
            if (c=="("){
                for (char a; j=0; j++){

                 }
            }
            
        }*/
        
    }
    public static void esBalanceda2(int a, int b) {
        if (a != b){
            System.out.println("no esta balanceada");
        }     
    }
    public static void esBalanceda(Stack pila) {
        if (pila.size() % 2 != 0){
            System.out.println("no esta balanceada");
        }     
    }
   
}
