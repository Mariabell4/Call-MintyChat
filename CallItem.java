package com.example.mintychat;

public class CallItem {
    private final String namaKontak;
    private final String waktu;
    private final boolean panggilanKeluar;
    private final boolean panggilanVideo;
    private final String statusBadge; // "online", "offline", "away", "dnd"

    public CallItem(String namaKontak, String waktu, boolean panggilanKeluar, boolean panggilanVideo, String statusBadge) {
        this.namaKontak = namaKontak;
        this.waktu = waktu;
        this.panggilanKeluar = panggilanKeluar;
        this.panggilanVideo = panggilanVideo;
        this.statusBadge = statusBadge;
    }

    public String getNamaKontak() {
        return namaKontak;
    }

    public String getWaktu() {
        return waktu;
    }

    public boolean isPanggilanKeluar() {
        return panggilanKeluar;
    }

    public boolean isPanggilanVideo() {
        return panggilanVideo;
    }

    public String getStatusBadge() {
        return statusBadge;
    }
}
