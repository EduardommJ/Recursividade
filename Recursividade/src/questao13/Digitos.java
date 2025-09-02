package questao13;

public class Digitos {
    

    public int somaDigitos(int n){

        if(n == 0){
            return 0;
        }else{
            
            return (n%10) + somaDigitos(n/10);
        }
    }
}
