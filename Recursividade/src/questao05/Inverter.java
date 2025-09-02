package questao05;

public class Inverter {
    
    public int inverter(int n, int x){
        if (n == 0){
            return x;
        }else{

            return inverter(n / 10, x*10 + n % 10);
            
        }
        
    }
}
