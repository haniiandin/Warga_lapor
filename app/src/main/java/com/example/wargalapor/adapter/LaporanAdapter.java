package com.example.wargalapor.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.wargalapor.R;
import com.example.wargalapor.model.laporan;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LaporanAdapter extends
        RecyclerView.Adapter<LaporanAdapter.LaporanViewHolder> {

    // Interface untuk handle klik item
    public interface OnItemClickListener {
        void onItemClick(laporan laporan);
    }

    private List<laporan>       listLaporan;
    private Context             context;
    private OnItemClickListener listener;

    public LaporanAdapter(Context context, List<laporan> listLaporan,
                          OnItemClickListener listener) {
        this.context     = context;
        this.listLaporan = listLaporan;
        this.listener    = listener;
    }

    @NonNull
    @Override
    public LaporanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_laporan, parent, false);
        return new LaporanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LaporanViewHolder holder, int position) {
        laporan laporan = listLaporan.get(position);

        // Isi data ke view
        holder.tvKategori.setText("🔧 " + laporan.getKategori());
        holder.tvAlamat.setText("📍 " + laporan.getAlamat());
        holder.tvKeterangan.setText(laporan.getKeterangan());
        holder.tvWaktu.setText(formatWaktu(laporan.getWaktu()));

        // Load foto thumbnail dari path lokal
        File fotoFile = new File(laporan.getFotoPath());
        if (fotoFile.exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(fotoFile.getAbsolutePath());
            holder.ivThumbnail.setImageBitmap(bitmap);
        } else {
            holder.ivThumbnail.setImageResource(
                    android.R.drawable.ic_menu_camera);
        }

        // Klik item → buka detail
        holder.itemView.setOnClickListener(v -> listener.onItemClick(laporan));
    }

    @Override
    public int getItemCount() {
        return listLaporan.size();
    }

    // ── Format timestamp jadi tanggal readable ────────────
    private String formatWaktu(long waktu) {
        SimpleDateFormat sdf = new SimpleDateFormat(
                "dd MMM yyyy, HH:mm", Locale.getDefault());
        return "🕐 " + sdf.format(new Date(waktu));
    }

    // ── Update data adapter ───────────────────────────────
    public void updateData(List<laporan> data) {
        this.listLaporan = data;
        notifyDataSetChanged();
    }

    // ── ViewHolder ────────────────────────────────────────
    static class LaporanViewHolder extends RecyclerView.ViewHolder {
        ImageView ivThumbnail;
        TextView  tvKategori, tvAlamat, tvKeterangan, tvWaktu;

        LaporanViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumbnail  = itemView.findViewById(R.id.ivThumbnail);
            tvKategori   = itemView.findViewById(R.id.tvKategoriItem);
            tvAlamat     = itemView.findViewById(R.id.tvAlamatItem);
            tvKeterangan = itemView.findViewById(R.id.tvKeteranganItem);
            tvWaktu      = itemView.findViewById(R.id.tvWaktuItem);
        }
    }
}
