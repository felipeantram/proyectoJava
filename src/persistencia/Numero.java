package persistencia;

public class Numero {
    private int dato;
    private int factorial;

    public Numero() {
        this.dato=0;
        this.factorial=1;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }
    
    public long getFactorial(){
        factorial = (int) calcularFactorial(this.dato);
        return factorial;
    }
    
    private long calcularFactorial(int numero){
        if(numero<=1)
            return 1 ;
            else
                return numero*calcularFactorial(numero-1);
    }
}