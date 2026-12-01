package com.example.mintychat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CallActivity extends AppCompatActivity {

    private LinearLayout layoutKosongCall;
    private RecyclerView rvRiwayatCall;
    private CallAdapter callAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_call);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        layoutKosongCall = findViewById(R.id.layoutKosongCall);
        rvRiwayatCall = findViewById(R.id.rvRiwayatCall);

        rvRiwayatCall.setLayoutManager(new LinearLayoutManager(this));
        callAdapter = new CallAdapter(CallHistoryManager.getRiwayat(), item -> {
            CallHistoryManager.tambahPanggilan(item.getNamaKontak(), item.isPanggilanVideo(), item.getStatusBadge());
            refreshRiwayat();
            Toast.makeText(this, "Memanggil " + item.getNamaKontak() + "...", Toast.LENGTH_SHORT).show();
        });
        rvRiwayatCall.setAdapter(callAdapter);

        findViewById(R.id.navChat).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });

        findViewById(R.id.navStory).setOnClickListener(v -> {
            startActivity(new Intent(this, StoryActivity.class));
            finish();
        });

        findViewById(R.id.navCommunity).setOnClickListener(v -> {
            startActivity(new Intent(this, CommunityActivity.class));
            finish();
        });

        findViewById(R.id.navProfile).setOnClickListener(v ->
                Toast.makeText(this, "Tab Profile segera hadir", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshRiwayat();
    }

    private void refreshRiwayat() {
        boolean kosong = CallHistoryManager.isKosong();
        layoutKosongCall.setVisibility(kosong ? View.VISIBLE : View.GONE);
        rvRiwayatCall.setVisibility(kosong ? View.GONE : View.VISIBLE);
        callAdapter.notifyDataSetChanged();
    }
}
