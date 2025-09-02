package questao07;

public class Vetor {
    


    public void inverter(int []v, int inicio, int fim){

        if(inicio >= fim){
            return;
        }else{
            int x = v[inicio];
            v[inicio] = v[fim];
            v[fim] = x;

            inverter(v, inicio + 1 , fim - 1);
        }

    
    }

    void imprimir(int []v, int tamanho){
        if(tamanho == 0){
            System.out.println();
        }else{
            imprimir(v, tamanho - 1);
            System.out.print(v[tamanho - 1] + " ");
        }
    }

   
}
           



