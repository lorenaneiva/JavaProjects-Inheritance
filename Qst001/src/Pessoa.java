public class Pessoa {
    private String name;
    private String address;
    private String tel;

    public Pessoa(){}

    public Pessoa(String name, String address, String tel){
        setName(name);
        setAddress(address);
        setTel(tel);
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setTel(String tel){
        this.tel = tel;
    }
    public String getName(){
        return this.name;
    }
    public String getAddress(){
        return this.address;
    }
    public String getTel(){
        return this.tel;
    }
}
