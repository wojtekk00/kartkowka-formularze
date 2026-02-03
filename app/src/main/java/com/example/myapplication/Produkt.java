package com.example.myapplication;

public class Produkt {
    public String nazwa;
    public int cena;
    public boolean czyPromocja;
    public int procent;
    public String kategoria;

    public Produkt(String nazwa, int cena, boolean czyPromocja, int procent, String kategoria) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.czyPromocja = czyPromocja;
        this.procent = procent;
        this.kategoria = kategoria;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    public boolean isCzyPromocja() {
        return czyPromocja;
    }

    public void setCzyPromocja(boolean czyPromocja) {
        this.czyPromocja = czyPromocja;
    }

    public int getProcent() {
        return procent;
    }

    public void setProcent(int procent) {
        this.procent = procent;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    @Override
    public String toString() {
        if (czyPromocja == true){
            return "Produkt:\n" +
                    "nazwa = " + nazwa + "\n" +
                    "cena = " + cena + "\n" +
                    "Czy promocja = " + czyPromocja + "\n" +
                    "Procent = " + procent + "\n" +
                    "Cena po promocji = " + (cena - ( cena * procent/100)) + "\n" +
                    "Kategoria = " + kategoria + "\n";
        }
        else{
            return "Produkt:\n" +
                    "nazwa = " + nazwa + "\n" +
                    "cena = " + cena + "\n" +
                    "Czy promocja = " + czyPromocja + "\n" +
                    "Kategoria = " + kategoria + "\n";
        }
    }
}
