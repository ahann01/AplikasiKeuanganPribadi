package service;

import java.util.ArrayList;
import model.Transaksi;

public class TransaksiService {
    // List utama untuk menyimpan semua data transaksi
    private ArrayList<Transaksi> list = new ArrayList<>();

    public void tambah(Transaksi t) {
        list.add(t);
    }

    public void update(int index, Transaksi t) {
        list.set(index, t);
    }

    public void hapus(int index) {
        list.remove(index);
    }

    public ArrayList<Transaksi> getAll() {
        return list;
    }

    // Hitung saldo
    public double getSaldo() {
        double saldo = 0;
        for (Transaksi t : list) {
            if (t.getJenis().equals("Pemasukan")) saldo += t.getNominal();
            else saldo -= t.getNominal();
        }
        return saldo;
    }
}
