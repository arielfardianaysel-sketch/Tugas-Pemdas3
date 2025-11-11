package PEMDAS.latihanOOP;

public class Segitiga {
     private int panjang, alas, tinggi;

    public void SetAlas(int a) {this.alas = a;}
    public void SetPanjang(int p) {this.panjang = p;}
    public void SetTinggi(int t) {this.tinggi = t;}

    public int GetAlas() {return alas;}
    public int GetPanjang() {return panjang;}
    public int GetTinggi() {return tinggi;}

     public double HitungLuas(){
         return(alas*tinggi/2);
     }
     public int HitungKeliling(){
         return(panjang+alas+tinggi);
     }
}