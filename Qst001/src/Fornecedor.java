public class Fornecedor extends Pessoa {
    private double creditValue;
    private double debtValue;

    public Fornecedor(String name, String adress, String tel, double creditValue, double debtValue){
        super(name, adress, tel);
        setCredit(creditValue);
        setDebt(debtValue);
    }
    public void setCredit(double creditValue){
        this.creditValue = creditValue;
    }
    public void setDebt(double debtValue){
        this.debtValue = debtValue;
    }
    public double getCredit(){
        return creditValue;
    }
    public double getDebt(){
        return debtValue;
    }
    public double getBalance(){
        return this.creditValue - this.debtValue;
    }
}
