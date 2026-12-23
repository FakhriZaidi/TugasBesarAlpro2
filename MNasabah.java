package TUBES;

import java.util.Scanner;

class MNasabah implements java.io.Serializable {
    int norek;
    String nama, pin;
    double saldo;

    void baca() {
        Scanner sc= new Scanner(System.in);
        System.out.print("input No rekening: "); norek=sc.nextInt();
        System.out.print("input Nama: "); nama=sc.next();
        System.out.print("input Saldo: "); saldo=sc.nextDouble();
        System.out.print("input pin: "); pin=sc.next();
    
    }

    void tulis(){
        System.out.println("Nasabah: " +norek +", " + nama+", " +saldo+ ", " +pin+ ">"); 
    }

    public static void main (String[] args){
    MNasabah R=new MNasabah();

    R.baca();
    R.tulis();
    }
}
