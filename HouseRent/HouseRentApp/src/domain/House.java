package domain;

public class House {
    public int id;
    public String host;
    public String tel;
    public String address;
    public int price;
    public String state;


    public House(int id, String host, String tel, String address, int price, String state) {
        this.id = id;
        this.host = host;
        this.tel = tel;
        this.address = address;
        this.price = price;
        this.state = state;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String toString() {
        return id + "\t\t" + host + '\t' + '\t'+
                tel + '\t'+ '\t' +  address + '\t' +
                price +  "\t" + state;
    }



}
