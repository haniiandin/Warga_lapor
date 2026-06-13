package com.example.wargalapor.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.wargalapor.DetailLaporanActivity;
import com.example.wargalapor.R;
import com.example.wargalapor.adapter.LaporanAdapter;
import com.example.wargalapor.db.LaporanRepository;
import com.example.wargalapor.model.laporan;
import java.util.List;

public class RiwayatFragment extends Fragment {

    private RecyclerView    rvLaporan;
    private LaporanAdapter  adapter;
    private LaporanRepository repository;
    private TextView        tvKosong;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_riwayat, container, false);

        rvLaporan  = view.findViewById(R.id.rvLaporan);
        tvKosong   = view.findViewById(R.id.tvKosong);
        repository = new LaporanRepository(requireContext());

        setupRecyclerView();
        muatData();

        return view;
    }

    private void setupRecyclerView() {
        rvLaporan.setLayoutManager(
                new LinearLayoutManager(requireContext()));
    }

    private void muatData() {
        List<laporan> listLaporan = repository.semuaLaporan();

        if (listLaporan.isEmpty()) {
            tvKosong.setVisibility(View.VISIBLE);
            rvLaporan.setVisibility(View.GONE);
            return;
        }

        tvKosong.setVisibility(View.GONE);
        rvLaporan.setVisibility(View.VISIBLE);

        adapter = new LaporanAdapter(requireContext(), listLaporan, laporan -> {
            // Klik item → kirim ke DetailLaporanActivity via Parcelable
            Intent intent = new Intent(requireContext(), DetailLaporanActivity.class);
            intent.putExtra("DATA_LAPORAN", laporan);
            startActivity(intent);
        });

        rvLaporan.setAdapter(adapter);
    }

    // Refresh data saat fragment ditampilkan ulang
    @Override
    public void onResume() {
        super.onResume();
        muatData();
    }
}