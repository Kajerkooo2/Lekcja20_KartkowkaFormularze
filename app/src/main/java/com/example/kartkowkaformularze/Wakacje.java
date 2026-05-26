package com.example.kartkowkaformularze;

public class Wakacje {
        private String nazwa;
        private String gdzie;

        private int cena;

        private String miesiacOd;
        private String miesiacDo;

        private int dzienOd;
        private int dzienDo;

    public Wakacje(String nazwa, String gdzie, int cena, String miesiacOd, String miesiacDo, int dzienOd, int dzienDo) {
        this.nazwa = nazwa;
        this.gdzie = gdzie;
        this.cena = cena;
        this.miesiacOd = miesiacOd;
        this.miesiacDo = miesiacDo;
        this.dzienOd = dzienOd;
        this.dzienDo = dzienDo;
    }

    public String getNazwa() {
        return nazwa;
    }

    public String getGdzie() {
        return gdzie;
    }

    public int getCena() {
        return cena;
    }

    public String getMiesiacOd() {
        return miesiacOd;
    }

    public String getMiesiacDo() {
        return miesiacDo;
    }

    public int getDzienOd() {
        return dzienOd;
    }

    public int getDzienDo() {
        return dzienDo;
    }
}
