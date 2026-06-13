package com.example.wargalapor.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.wargalapor.model.laporan;
import java.util.List;

@Dao
public interface LaporanDao {

    @Insert
    void insert(laporan laporan);

    @Query("SELECT * FROM laporan ORDER BY waktu DESC")
    List<laporan> getAllLaporan();

    @Query("DELETE FROM laporan WHERE id = :id")
    void deleteById(int id);
}
