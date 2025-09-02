public class Imprimir {
    

    public void imprimirDrescente(int x){

        if(x < 0){
            System.out.println();
        }else{
            System.out.print(x + ", ");
            imprimirDrescente(x - 1);
        }
    }

     public void imprimirCrescente(int x){

        if(x < 0){
            System.out.println();
        }else{
            imprimirCrescente(x - 1);
            System.out.print(x + ", ");
            
        }
    }
}
