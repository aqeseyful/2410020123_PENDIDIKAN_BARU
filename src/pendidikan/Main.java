/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pendidikan;

import java.util.ArrayList;
import Halaman.frameUtama;

/**
 *
 * @author mrspy
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // new frameUtama().setVisible(true); // Uncomment jika class frameUtama sudah dibuat
        
        // ==========================================
        // 1. CONTOH ARRAY STATIS (Sama persis)
        // ==========================================
        /* int tahun[] = new int[5];
        String negara[] = new String[3];
        
        tahun[0] = 2005;
        tahun[1] = 2006;
        tahun[2] = 2007;
        tahun[3] = 2008;
        tahun[4] = 2009;
        
        negara[0] = "Indonesia";
        negara[1] = "Malaysia";
        negara[2] = "Singapore";
        
        System.out.println(tahun.length + "\n" + negara.length);
        System.out.println(tahun[3] + "\n" + negara[0]); */
        
        // ==========================================
        // 2. CONTOH ARRAY DINAMIS (Sama persis)
        // ==========================================
        /* ArrayList<Integer> umur = new ArrayList<>();
        ArrayList<String> buah = new ArrayList<>();
        umur.add(100);
        umur.add(200);
        umur.add(300);
        umur.add(400);
        umur.add(500);
        
        buah.add("Jeruk");
        buah.add("Orange");
        buah.add("Apple");
        int index = buah.indexOf("Orange");
        System.out.println(index); */
        
        /* System.out.println(umur.size() + " " + buah.size());
        System.out.println(umur + " " + buah);
        umur.remove(3);
        buah.remove(0);
        System.out.println(umur.size() + " " + buah.size());
        System.out.println(umur + " " + buah); */
        
        // ==========================================
        // 3. PENGGUNAAN CLASS AKTIVITAS PENDIDIKAN (Sama dengan model Karyawan)
        // ==========================================
        /* AktivitasPendidikan aktivitas = new AktivitasPendidikan();
        aktivitas.setNamaAktivitas("Ujian Akhir Semester");
        aktivitas.setJenisAktivitas("Kurikuler");
        aktivitas.setStatusAktivitas("Wajib");
        aktivitas.setDurasiJam(3);
        System.out.print(aktivitas.getNamaAktivitas() + "\n" + aktivitas.getJenisAktivitas() + "\n" +
                aktivitas.getStatusAktivitas() + "\n" + aktivitas.getDurasiJam() + " Jam\n"); */
        
        /* AktivitasPendidikan tesAktivitas = new AktivitasPendidikan();
        tesAktivitas.inputNama("Workshop OOP Java");
        tesAktivitas.inputNama("Seminar PKN");
        tesAktivitas.inputJenis("Ekstrakurikuler");
        tesAktivitas.inputJenis("Sosial");
        tesAktivitas.inputStatus("Pilihan");
        tesAktivitas.inputStatus("Wajib");
        tesAktivitas.inputDurasi(4);
        tesAktivitas.inputDurasi(2); 
        
        System.out.println(tesAktivitas.listDataNama());
        System.out.println(tesAktivitas.listDataJenis());
        System.out.println(tesAktivitas.listDataStatus());
        System.out.println(tesAktivitas.listDataDurasi());
        tesAktivitas.cariData("Workshop OOP Java"); */

        // ==========================================
        // 4. PENGGUNAAN CLASS LEGALISIR (Sama dengan model Karyawan)
        // ==========================================
        /* Legalisir tesLegalisir = new Legalisir();
        tesLegalisir.inputNama("Budi Santoso");
        tesLegalisir.inputNama("Siti Aminah");
        tesLegalisir.inputJenis("Ijazah");
        tesLegalisir.inputJenis("Transkrip");
        tesLegalisir.inputStatus("Selesai");
        tesLegalisir.inputStatus("Proses");
        tesLegalisir.inputJumlah(5);
        tesLegalisir.inputJumlah(3);
        
        System.out.println(tesLegalisir.listDataNama());
        tesLegalisir.cariData("Budi Santoso"); */

        // ==========================================
        // 5. PENGGUNAAN CLASS PENGUMUMAN (Sama dengan model Karyawan)
        // ==========================================
        /* Pengumuman tesPengumuman = new Pengumuman();
        tesPengumuman.inputJudul("Libur Semester Ganjil");
        tesPengumuman.inputJudul("Pendaftaran Beasiswa");
        tesPengumuman.inputKategori("Akademik");
        tesPengumuman.inputKategori("Kemahasiswaan");
        tesPengumuman.inputStatus("Aktif");
        tesPengumuman.inputStatus("Arsip");
        tesPengumuman.inputId(101);
        tesPengumuman.inputId(102);
        
        System.out.println(tesPengumuman.listDataJudul());
        tesPengumuman.cariData("Pendaftaran Beasiswa"); */
    }
}