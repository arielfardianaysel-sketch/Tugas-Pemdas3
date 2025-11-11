package PEMDAS.latihanOOP;

public class Persegi {
    private int sisi;

    public void SetPersegi(int s) {this.sisi = s;}
    public int GetPersegi() {return sisi;}

    public int HitungLuas() {return(sisi*sisi);}
    public int KelilingKeliling() {return(4*sisi);}
}
