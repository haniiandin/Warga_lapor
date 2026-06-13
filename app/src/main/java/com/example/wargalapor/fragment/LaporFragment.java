package com.example.wargalapor.fragment;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.*;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.example.wargalapor.R;
import com.example.wargalapor.SessionManager;
import com.example.wargalapor.UploadService;
import com.example.wargalapor.db.LaporanRepository;
import com.example.wargalapor.model.laporan;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.textfield.TextInputEditText;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class LaporFragment extends Fragment {

    private static final int REQUEST_CAMERA  = 200;
    private static final int REQUEST_LOC     = 201;

    private TextInputEditText etKategori, etAlamat, etKeterangan;
    private ImageView         ivPreviewFoto;
    private TextView          tvKoordinat;
    private Button            btnAmbilFoto, btnKirim;

    private String  fotoPath = "";
    private double  lat = 0, lng = 0;

    private FusedLocationProviderClient fusedClient;
    private LaporanRepository           repository;
    private SessionManager              session;

    private Uri fotoUri;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lapor, container, false);

        // Init views
        etKategori    = view.findViewById(R.id.etKategori);
        etAlamat      = view.findViewById(R.id.etAlamat);
        etKeterangan  = view.findViewById(R.id.etKeterangan);
        ivPreviewFoto = view.findViewById(R.id.ivPreviewFoto);
        tvKoordinat   = view.findViewById(R.id.tvKoordinatLapor);
        btnAmbilFoto  = view.findViewById(R.id.btnAmbilFoto);
        btnKirim      = view.findViewById(R.id.btnKirim);

        fusedClient  = LocationServices.getFusedLocationProviderClient(requireActivity());
        repository   = new LaporanRepository(requireContext());
        session      = new SessionManager(requireContext());

        ambilLokasi();

        btnAmbilFoto.setOnClickListener(v -> bukaKamera());
        btnKirim.setOnClickListener(v -> kirimLaporan());

        return view;
    }

    // ── Ambil lokasi GPS ──────────────────────────────────
    private void ambilLokasi() {
        if (ActivityCompat.checkSelfPermission(requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_LOC);
            return;
        }
        fusedClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                lat = location.getLatitude();
                lng = location.getLongitude();
                tvKoordinat.setText("📍 Lat: " + lat + " | Lng: " + lng);
            }
        });
    }

    // ── Buka kamera & simpan ke file ──────────────────────
    private void bukaKamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        File fotoFile = buatFileFoto();
        if (fotoFile != null) {
            fotoUri = FileProvider.getUriForFile(
                    requireContext(),
                    requireContext().getPackageName() + ".provider",
                    fotoFile);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, fotoUri);
            startActivityForResult(intent, REQUEST_CAMERA);
        }
    }

    private File buatFileFoto() {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                .format(new Date());
        String namaFile  = "FOTO_" + timeStamp;
        File storageDir  = requireActivity()
                .getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        try {
            File file = File.createTempFile(namaFile, ".jpg", storageDir);
            fotoPath = file.getAbsolutePath();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CAMERA &&
                resultCode == android.app.Activity.RESULT_OK) {
            ivPreviewFoto.setVisibility(View.VISIBLE);
            ivPreviewFoto.setImageURI(fotoUri);
        }
    }

    // ── Simpan laporan ke Room DB ─────────────────────────
    private void kirimLaporan() {
        String kategori   = etKategori.getText().toString().trim();
        String alamat     = etAlamat.getText().toString().trim();
        String keterangan = etKeterangan.getText().toString().trim();

        if (kategori.isEmpty() || alamat.isEmpty() ||
                keterangan.isEmpty() || fotoPath.isEmpty()) {
            Toast.makeText(requireContext(),
                    "Semua field & foto wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        laporan laporan = new laporan(
                session.getNamaUser(),
                kategori, keterangan, alamat,
                lat, lng, fotoPath,
                System.currentTimeMillis()
        );

        repository.simpanLaporan(laporan);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(requireContext(),
                    Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 300);
            }
        }

        Intent intent = new Intent(requireContext(), UploadService.class);
        requireActivity().startService(intent);

        Toast.makeText(requireContext(), "✅ Laporan tersimpan!", Toast.LENGTH_SHORT).show();
        bersihkanForm();
    }

    private void bersihkanForm() {
        etKategori.setText("");
        etAlamat.setText("");
        etKeterangan.setText("");
        ivPreviewFoto.setVisibility(View.GONE);
        fotoPath = "";
    }
}