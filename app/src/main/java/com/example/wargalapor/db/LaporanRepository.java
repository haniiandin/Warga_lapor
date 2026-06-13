package com.example.wargalapor.db;

import android.content.Context;
import com.example.wargalapor.model.laporan;
import java.util.List;

public class LaporanRepository {

    private LaporanDao dao;

    public LaporanRepository(Context context) {
        LaporanDatabase db = LaporanDatabase.getInstance(context);
        dao = db.laporanDao();
    }

    public void simpanLaporan(laporan laporan) {
        dao.insert(laporan);
    }

    public List<laporan> semuaLaporan() {
        return dao.getAllLaporan();
    }
}
