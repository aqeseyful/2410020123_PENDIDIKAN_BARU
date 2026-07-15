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
public class Legalisir {
    private String namaAlumni, jenisDokumen, statusLegalisir;
    private int jumlahLembar;
    
    private ArrayList<String> dataNama;
    private ArrayList<String> dataJenis;
    private ArrayList<String> dataStatus;
    private ArrayList<Integer> dataJumlah;
    
    public Legalisir() {
        /// konstruktor1
        this.dataNama = new ArrayList<>();
        this.dataJenis = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataJumlah = new ArrayList<>();
    }
    
    public Legalisir(String nama, String jenis, String status, int jumlah) {
        this.jenisDokumen = jenis;
        this.namaAlumni = nama;
        this.statusLegalisir = status;
        this.jumlahLembar = jumlah;
        
        this.dataNama = new ArrayList<>();
        this.dataJenis = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataJumlah = new ArrayList<>();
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
    
    public void inputJumlah(Integer jumlah) {
        this.dataJumlah.add(jumlah);
    }
    
    public ArrayList<Integer> listDataJumlah() {
        return this.dataJumlah;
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
            int jumlah = this.dataJumlah.get(i);
            String pesan = "Nama Alumni : " + nama + "\nJenis Dokumen : " + jenis + 
                    "\nStatus : " + status + "\nJumlah Lembar : " + jumlah;
            JOptionPane.showMessageDialog(null, pesan);
        }
    }
            
    public String getNamaAlumni() {
        return this.namaAlumni;
    }
    
    public String getJenisDokumen() {
        return this.jenisDokumen;
    }
    
    public String getStatusLegalisir() {
        return this.statusLegalisir;
    }
    
    public int getJumlahLembar() {
        return this.jumlahLembar;
    }
    
    public void setNamaAlumni(String nama) {
        this.namaAlumni = nama;
    }
    
    public void setJenisDokumen(String jenis) {
        this.jenisDokumen = jenis;
    }
    
    public void setStatusLegalisir(String status) {
        this.statusLegalisir = status;
    }
    
    public void setJumlahLembar(int jumlah) {
        this.jumlahLembar = jumlah;
    }
}