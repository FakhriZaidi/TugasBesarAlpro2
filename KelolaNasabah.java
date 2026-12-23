package TUBES;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class KelolaNasabah {
    
    void MenuKelolaNasabah(){
        //add, update, hapus, ubah pin
        // laporan
        // boleh buat file transaksi 
        // kode transaksi
        Scanner sc = new Scanner(System.in);
        System.out.println("== Menu Kelola Data Nasabah ==");
        System.out.println("1. Tampilkan seluruh data nasabah");
        System.out.println("2. Tambahkan data nasabah baru");
        System.out.println("3. Update data nasabah");
        System.out.println("4. Hapus data nasabah");
        System.out.println("5. Reset pin");
        System.out.println("6. Ubah pin");
        System.out.println("7. Generate Report");
        System.out.println("0. Keluar");
        System.out.println("Pilihan Anda : ");int x=sc.nextInt();
        ProsesMenu(x);
    }

    void ProsesMenu(int Pil){
        String nf="C:\\Users\\Fakhri\\Desktop\\Sarjanaku\\Kuliah\\2026 (3)\\Algoritma dan Pemrograman II\\Tugas\\java projects versi 2\\java projects versi 2\\DATA ARSIP\\nasabah.dat";
        String ntemp="C:\\Users\\Fakhri\\Desktop\\Sarjanaku\\Kuliah\\2026 (3)\\Algoritma dan Pemrograman II\\Tugas\\java projects versi 2\\java projects versi 2\\DATA ARSIP\\temp.dat";
        switch (Pil) {
            case 1: BacaArsip(nf); break;
            case 2: AddNasabah(nf, ntemp); break;
            case 3:  break;
            case 4:  break;
            case 5:  break;
            case 6:  break;
            case 7:  break;
            case 0: exit();break;
        
            default:
                break;
        }
    }

    void exit(){
        exit();
    }

    void Login(){
        
    }


    void BuatArsip(String nf) {
        ObjectOutputStream out = null;
        try {
            out = new ObjectOutputStream(new FileOutputStream(nf));
            for (int i = 1; i <= 3; i++) {
                System.out.println("Data Nasabah ke-" + i + ":");
                MNasabah x = new MNasabah();
                x.baca();
                out.writeObject(x);
            }
            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void Login(String nf) {
        Scanner sc = new Scanner(System.in);
        MNasabah x = new MNasabah();
        boolean log = false;
        int total = 0;
        ObjectInputStream in = null;
        try {
            in = new ObjectInputStream(new FileInputStream(nf));
            Object curR = in.readObject();
            try {
                System.out.print("input norek: "); int inorek = sc.nextInt();
                System.out.print("input pin: "); String ipin = sc.next();
                while ((true) && (log == false)) {
                    x = (MNasabah) curR;
                    if ((x.norek == inorek) && (x.pin.equals(ipin))) {
                        log = true; 
                    }
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            in.close();
            System.out.println("\nTotal record: " + total);
            if (log == true) {
                System.out.print("login sukses");
            } else {
                System.out.print("login gagal");
            }
        } catch (ClassNotFoundException e) {
            System.out.print("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    void BacaArsip(String nf) {
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        try {
            in = new ObjectInputStream(new FileInputStream(nf));
            Object curR = in.readObject();
            try {
                while (true) {
                    x = (MNasabah) curR;
                    x.tulis();
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            in.close();
            System.out.println("\nTotal record: " + total);
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void AddNasabah1(String nf, String ntemp) {
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        ObjectOutputStream out = null; 
        try {
            in = new ObjectInputStream(new FileInputStream(nf));
            out = new ObjectOutputStream(new FileOutputStream(ntemp));
            Object curR = in.readObject();
            try {
                while (true) {
                    x = (MNasabah) curR;
                    out.writeObject(x);
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            System.out.println("\nTotal record: " + total);
            x = new MNasabah();
            System.out.println("Nasabah : "); x.baca();
            out.writeObject(x);
            in.close();
            out.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void AddNasabah2(String ntemp, String nf) {
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        ObjectOutputStream out = null;
        try {
            
            in = new ObjectInputStream(new FileInputStream(ntemp));
            out = new ObjectOutputStream(new FileOutputStream(nf));
            Object curR = in.readObject();
            try {
                while (true) {
                    x = (MNasabah) curR;
                    out.writeObject(x);
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            System.out.println("\nTotal record : " + total);
            in.close();
            out.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void CopyFile(String nf1, String nf2) {
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        ObjectOutputStream out = null;
        try {
            
            in = new ObjectInputStream(new FileInputStream(nf1));
            out = new ObjectOutputStream(new FileOutputStream(nf2));
            Object curR = in.readObject();
            try {
                while (true) {
                    x = (MNasabah) curR;
                    out.writeObject(x);
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            System.out.println("\nTotal record : " + total);
            in.close();
            out.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    void AddNasabah(String nf, String ntemp) {
        AddNasabah1(nf, ntemp);
        // AddNasabah2(ntemp, nf);
        CopyFile(ntemp, nf);
    }

    void DeleteNasabah(String nf, String ntemp) {
        Scanner sc = new Scanner(System.in);
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        ObjectOutputStream out = null; 
        try {
            in = new ObjectInputStream(new FileInputStream(nf));
            out = new ObjectOutputStream(new FileOutputStream(ntemp));
            Object curR = in.readObject();
            try {
                System.out.print("input norek hapus: "); int inorek = sc.nextInt();
                while (true) {
                    x = (MNasabah) curR;
                    if (x.norek!=inorek){
                        out.writeObject(x);
                    }
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            System.out.println("\nTotal record: " + total);
            out.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
        CopyFile(ntemp, nf);
    }

    void EditNasabah(String nf, String ntemp) {
        Scanner sc = new Scanner(System.in);
        MNasabah x = new MNasabah();
        int total = 0;
        ObjectInputStream in = null;
        ObjectOutputStream out = null; 
        try {
            in = new ObjectInputStream(new FileInputStream(nf));
            out = new ObjectOutputStream(new FileOutputStream(ntemp));
            Object curR = in.readObject();
            try {
                System.out.print("input norek setor: "); int inorek = sc.nextInt();
                while (true) {
                    x = (MNasabah) curR;
                    if (x.norek==inorek){
                        System.out.print("input jumlah setor "); double setor = sc.nextDouble();
                        x.saldo=x.saldo+setor;
                    }
                    out.writeObject(x);
                    total++;
                    curR = in.readObject();
                }
            } catch (EOFException e) {
            }
            System.out.println("\nTotal record: " + total);
            out.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Class tidak ditemukan");
        } catch (IOException e) {
            e.printStackTrace();
        }
        CopyFile(ntemp, nf);
    }




    public static void main(String[] args) {
        KelolaNasabah f = new KelolaNasabah();
        String nf="C:\\Users\\Fakhri\\Desktop\\Sarjanaku\\Kuliah\\2026 (3)\\Algoritma dan Pemrograman II\\Tugas\\java projects versi 2\\java projects versi 2\\DATA ARSIP\\nasabah.dat";
        String ntemp="C:\\Users\\Fakhri\\Desktop\\Sarjanaku\\Kuliah\\2026 (3)\\Algoritma dan Pemrograman II\\Tugas\\java projects versi 2\\java projects versi 2\\DATA ARSIP\\temp.dat";


        // f.BuatArsip(nf);
        f.BacaArsip(nf);
        // f.AddNasabah(nf, ntemp);
        // f.DeleteNasabah(nf, ntemp);
        f.EditNasabah(nf, ntemp);
        f.BacaArsip(nf);    
        // f.Login(nf);
    }
}
