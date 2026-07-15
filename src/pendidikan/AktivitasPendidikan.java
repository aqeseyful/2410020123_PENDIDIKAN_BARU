/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pendidikan;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author mrspy
 */
public class AktivitasPendidikan {
    private String namaAktivitas, jenisAktivitas, statusAktivitas;
    private int durasiJam;
    
    private ArrayList<String> dataNama;
    private ArrayList<String> dataJenis;
    private ArrayList<String> dataStatus;
    private ArrayList<Integer> dataDurasi;
    
    public AktivitasPendidikan() {
        /// konstruktor1
        this.dataNama = new ArrayList<>();
        this.dataJenis = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataDurasi = new ArrayList<>();
    }
    
    public AktivitasPendidikan(String nama, String jenis, String status, int durasi) {
        this.jenisAktivitas = jenis;
        this.namaAktivitas = nama;
        this.statusAktivitas = status;
        this.durasiJam = durasi;
        
        this.dataNama = new ArrayList<>();
        this.dataJenis = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataDurasi = new ArrayList<>();
    }
    
    public void inputNama(String nama) {
        this.dataNama.add(nama);
    }
    
    public ArrayList<String> listDataNama() {
        return this.dataNama;
    }
    
    public void inputJenis(String jenis) {
        this.dataJenis.add(jenis);
    }
    
    public ArrayList<String> listDataJenis() {
        return this.dataJenis;
    }
    
    public void inputStatus(String status) {
        this.dataStatus.add(status);
    }
    
    public ArrayList<String> listDataStatus() {
        return this.dataStatus;
    }
    
    public void inputDurasi(Integer durasi) {
        this.dataDurasi.add(durasi);
    }
    
    public ArrayList<Integer> listDataDurasi() {
        return this.dataDurasi;
    }
    
    private int indexDataArray(String data) {
        int index = -1;
        index = this.dataNama.indexOf(data);
        if (index > -1) {
            index = index; 
        } else {
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
        }
        return index;
    }
    
    public void cariData(String data) {
        int i = indexDataArray(data);
        if (i >= 0) {
            String nama = this.dataNama.get(i);
            String jenis = this.dataJenis.get(i);
            String status = this.dataStatus.get(i);
            int durasi = this.dataDurasi.get(i);
            String pesan = "Nama Aktivitas : " + nama + "\nJenis : " + jenis + 
                    "\nStatus : " + status + "\nDurasi : " + durasi + " Jam";
            JOptionPane.showMessageDialog(null, pesan);
        }
    }
            
    public String getNamaAktivitas() {
        return this.namaAktivitas;
    }
    
    public String getJenisAktivitas() {
        return this.jenisAktivitas;
    }
    
    public String getStatusAktivitas() {
        return this.statusAktivitas;
    }
    
    public int getDurasiJam() {
        return this.durasiJam;
    }
    
    public void setNamaAktivitas(String nama) {
        this.namaAktivitas = nama;
    }
    
    public void setJenisAktivitas(String jenis) {
        this.jenisAktivitas = jenis;
    }
    
    public void setStatusAktivitas(String status) {
        this.statusAktivitas = status;
    }
    
    public void setDurasiJam(int durasi) {
        this.durasiJam = durasi;
    }
}