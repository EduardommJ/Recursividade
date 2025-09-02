package questao08;

public class Contagem {
    
    public int contarDigito(int k, int n){

        if(k <= 9){
            return 0;
        }else{

            int cont = 0;
            int ultimo = k % 10;
            int sobra = k / 10;
            if(ultimo == n){
                cont += 1;
            }

            return cont + contarDigito(k = sobra, n);
        }
    }
}
