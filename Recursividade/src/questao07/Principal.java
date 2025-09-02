package questao07;

public class Principal {
    public static void main(String [] args){

        int[] vet = {1,2,3,4,5};

        Vetor inverter = new Vetor();

        inverter.imprimir(vet,5);
        
        inverter.inverter(vet, 0, 4);

        inverter.imprimir(vet, 5);

        
    }
}
