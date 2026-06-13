package com.example.wargalapor;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.wargalapor.model.laporan;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DetailLaporanActivity extends AppCompatActivity {

    private ImageView ivFoto;
    private TextView tvKategori, tvPelapor, tvAlamat, tvKoordinat, tvKeterangan, tvWaktu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_laporan);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detail Laporan");
        }

        ivFoto = findViewById(R.id.ivFotoDetail);
        tvKategori = findViewById(R.id.tvKategoriDetail);
        tvPelapor = findViewById(R.id.tvPelaporDetail);
        tvAlamat = findViewById(R.id.tvAlamatDetail);
        tvKoordinat = findViewById(R.id.tvKoordinatDetail);
        tvKeterangan = findViewById(R.id.tvKeteranganDetail);
        tvWaktu = findViewById(R.id.tvWaktuDetail);

        laporan laporan = (laporan) getIntent().getParcelableExtra("DATA_LAPORAN");

        if (laporan != null) {
            tampilkanData(laporan);
        }
    }

    private void tampilkanData(laporan laporan) {
        tvKategori.setText(laporan.getKategori());
        tvPelapor.setText(laporan.getNamaUser());
        tvAlamat.setText(laporan.getAlamat());
        tvKoordinat.setText(
                "📍 Lat: " + laporan.getLatitude() + " | Lng: " + laporan.getLongitude());
        tvKeterangan.setText(laporan.getKeterangan());
        tvWaktu.setText(formatWaktu(laporan.getWaktu()));

        File fotoFile = new File(laporan.getFotoPath());
        if (fotoFile.exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(fotoFile.getAbsolutePath());
            ivFoto.setImageBitmap(bitmap);
        } else {
            ivFoto.setImageResource(android.R.drawable.ic_menu_camera);
        }
    }

    private String formatWaktu(long waktu) {
        SimpleDateFormat sdf = new SimpleDateFormat(
                "dd MMM yyyy, HH:mm", Locale.getDefault());
        return "🕐 " + sdf.format(new Date(waktu));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
