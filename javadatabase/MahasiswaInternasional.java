/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javadatabase;

/**
 *
 * @author USER
 */
public class MahasiswaInternasional extends Mahasiswa {

    public MahasiswaInternasional(String nim, String nama, int tahunmasuk) {
        super(nim, nama, tahunmasuk);
    }

    @Override
    public double hitungBiaya(int sks) {
        return sks * 300000 + 5000000;
    }
}

