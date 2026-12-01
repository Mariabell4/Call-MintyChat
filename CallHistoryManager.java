package com.example.mintychat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CallHistoryManager {

    private static final List<CallItem> riwayatCall = new ArrayList<>();

    public static List<CallItem> getRiwayat() {
        return riwayatCall;
    }

    public static void tambahPanggilan(String namaKontak, boolean isVideo, String statusBadge) {
        String jamSekarang = new SimpleDateFormat("HH.mm", Locale.getDefault()).format(new Date());
        String waktuLabel = "Hari ini " + jamSekarang;
        riwayatCall.add(0, new CallItem(namaKontak, waktuLabel, true, isVideo, statusBadge));
    }

    public static boolean isKosong() {
        return riwayatCall.isEmpty();
    }
}
