package t1;
public class Cuenta_bancaria {

    private String numero_cuenta;
    private double saldo;
    private String tipo_de_cuenta; 

    public Cuenta_bancaria(){
        this.numero_cuenta= "0";
        this.saldo= 0.0;
        this.tipo_de_cuenta= "no asignada"; 
    }
    public Cuenta_bancaria(String numero_cuenta, String tipo_de_cuenta){
        this.numero_cuenta = numero_cuenta;
        this.saldo = 0.0;   
        this.tipo_de_cuenta = tipo_de_cuenta; 
    }
  
    public  Cuenta_bancaria(String numero_cuenta, double saldo, String tipo_de_cuenta){
        this.numero_cuenta = numero_cuenta;
        this.saldo = saldo;
        this.tipo_de_cuenta = tipo_de_cuenta; 
    }

    public String getNumero_cuenta() {
        return numero_cuenta;
    }   
    public void setNumero_cuenta(String numero_cuenta) {
        this.numero_cuenta = numero_cuenta;
    }
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public String getTipo_de_cuenta() {
        return tipo_de_cuenta;
    }
    public void setTipoDeCuenta(String tipo_de_cuenta) {
        this.tipo_de_cuenta = tipo_de_cuenta;
    }
   @Override
    public String toString() {
    return "Numero de cuenta: " + this.numero_cuenta +
           "\nSaldo: " + this.saldo +
           "\nTipo de cuenta: " + this.tipo_de_cuenta;
}

}
