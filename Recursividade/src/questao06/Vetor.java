package questao06;

public class Vetor {
    
    public int calcularVetor(int []v, int tamanho){

        if(tamanho == 0){
            return 0;
        }else{
            
            return v[tamanho - 1] + calcularVetor(v, tamanho - 1);
        }
    }



}
