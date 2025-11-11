package PEMDAS.latihanOOP;

public class Lingkaran {
    private double jarijari;

    public void SetLingkaran (double r) {this.jarijari = r;}
    public double GetLingkaran() {return jarijari;}
    private double GetPhi(){
        if(jarijari % 7 ==0) return(22/7f);
        else return(3.14);
    }

    public double HitungLuas() {return(GetPhi()*jarijari*jarijari);}
    public double HitungKeliling() {return(GetPhi()*jarijari*2);}

}
