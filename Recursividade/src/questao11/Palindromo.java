package questao11;

public class Palindromo {
    
    public boolean isPalindromo(String palavra, int inicio, int fim){
        if(inicio >= fim){
            return true;
        }else if(palavra.charAt(inicio) != palavra.charAt(fim)){
            return false;
        }else{
            return isPalindromo(palavra, inicio + 1, fim - 1);
        }
        

    }
}
