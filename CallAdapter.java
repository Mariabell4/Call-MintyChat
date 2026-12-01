package com.example.mintychat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CallAdapter extends RecyclerView.Adapter<CallAdapter.CallViewHolder> {

    public interface OnCallAgainListener {
        void onCallAgain(CallItem item);
    }

    private final List<CallItem> items;
    private final OnCallAgainListener listener;

    public CallAdapter(List<CallItem> items, OnCallAgainListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CallViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_call_recent, parent, false);
        return new CallViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CallViewHolder holder, int position) {
        CallItem item = items.get(position);
        holder.tvNamaCall.setText(item.getNamaKontak());
        holder.tvWaktuCall.setText(item.getWaktu());
        holder.tvArahCall.setText(item.isPanggilanKeluar() ? "↗ " : "↙ ");
        holder.btnAksiPanggilUlang.setText(item.isPanggilanVideo() ? "🎥" : "📞");

        holder.btnAksiPanggilUlang.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCallAgain(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class CallViewHolder extends RecyclerView.ViewHolder {
        View avatarCall, badgeStatusCall;
        TextView tvNamaCall, tvArahCall, tvWaktuCall, btnAksiPanggilUlang;

        CallViewHolder(@NonNull View itemView) {
            super(itemView);
            avatarCall = itemView.findViewById(R.id.avatarCall);
            badgeStatusCall = itemView.findViewById(R.id.badgeStatusCall);
            tvNamaCall = itemView.findViewById(R.id.tvNamaCall);
            tvArahCall = itemView.findViewById(R.id.tvArahCall);
            tvWaktuCall = itemView.findViewById(R.id.tvWaktuCall);
            btnAksiPanggilUlang = itemView.findViewById(R.id.btnAksiPanggilUlang);
        }
    }
}
