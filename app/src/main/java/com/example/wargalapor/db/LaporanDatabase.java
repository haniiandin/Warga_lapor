package com.example.wargalapor.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.wargalapor.model.laporan;

@Database(entities = {laporan.class}, version = 1, exportSchema = false)
public abstract class LaporanDatabase extends RoomDatabase {

    private static LaporanDatabase instance;

    public abstract LaporanDao laporanDao();

    // Singleton agar DB hanya dibuat sekali
    public static synchronized LaporanDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            LaporanDatabase.class,
                            "wargalapor_db"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries() // untuk kemudahan, nanti bisa pakai AsyncTask
                    .build();
        }
        return instance;
    }
}