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
public class Pengumuman {
    private String judulPengumuman, kategoriPengumuman, statusPengumuman;
    private int idPengumuman;
    
    private ArrayList<String> dataJudul;
    private ArrayList<String> dataKategori;
    private ArrayList<String> dataStatus;
    private ArrayList<Integer> dataId;
    
    public Pengumuman() {
        /// konstruktor1
        this.dataJudul = new ArrayList<>();
        this.dataKategori = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataId = new ArrayList<>();
    }
    
    public Pengumuman(String judul, String kategori, String status, int id) {
        this.kategoriPengumuman = kategori;
        this.judulPengumuman = judul;
        this.statusPengumuman = status;
        this.idPengumuman = id;
        
        this.dataJudul = new ArrayList<>();
        this.dataKategori = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataId = new ArrayList<>();
    }
    
    public void inputJudul(String judul) {
        this.dataJudul.add(judul);
    }
    
    public ArrayList<String> listDataJudul() {
        return this.dataJudul;
    }
    
    public void inputKategori(String kategori) {
        this.dataKategori.add(kategori);
    }
    
    public ArrayList<String> listDataKategori() {
        return this.dataKategori;
    }
    
    public void inputStatus(String status) {
        this.dataStatus.add(status);
    }
    
    public ArrayList<String> listDataStatus() {
        return this.dataStatus;
    }
    
    public void inputId(Integer id) {
        this.dataId.add(id);
    }
    
    public ArrayList<Integer> listDataId() {
        return this.dataId;
    }
    
    private int indexDataArray(String data) {
        int index = -1;
        index = this.dataJudul.indexOf(data);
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
            String judul = this.dataJudul.get(i);
            String kategori = this.dataKategori.get(i);
            String status = this.dataStatus.get(i);
            int id = this.dataId.get(i);
            String pesan = "Judul Pengumuman : " + judul + "\nKategori : " + kategori + 
                    "\nStatus : " + status + "\nID Pengumuman : " + id;
            JOptionPane.showMessageDialog(null, pesan);
        }
    }
            
    public String getJudulPengumuman() {
        return this.judulPengumuman;
    }
    
    public String getKategoriPengumuman() {
        return this.kategoriPengumuman;
    }
    
    public String getStatusPengumuman() {
        return this.statusPengumuman;
    }
    
    public int getIdPengumuman() {
        return this.idPengumuman;
    }
    
    public void setJudulPengumuman(String judul) {
        this.judulPengumuman = judul;
    }
    
    public void setKategoriPengumuman(String kategori) {
        this.kategoriPengumuman = kategori;
    }
    
    public void setStatusPengumuman(String status) {
        this.statusPengumuman = status;
    }
    
    public void setIdPengumuman(int id) {
        this.idPengumuman = id;
    }
}