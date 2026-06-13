package com.example.wargalapor.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "laporan")
public class laporan implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String namaUser;
    private String kategori;
    private String keterangan;
    private String alamat;
    private double latitude;
    private double longitude;
    private String fotoPath;     // path foto dari kamera
    private long waktu;          // timestamp

    // ── Constructor utama ──────────────────────────────
    public laporan(String namaUser, String kategori, String keterangan,
                   String alamat, double latitude, double longitude,
                   String fotoPath, long waktu) {
        this.namaUser    = namaUser;
        this.kategori    = kategori;
        this.keterangan  = keterangan;
        this.alamat      = alamat;
        this.latitude    = latitude;
        this.longitude   = longitude;
        this.fotoPath    = fotoPath;
        this.waktu       = waktu;
    }

    // ── Parcelable ─────────────────────────────────────
    protected laporan(Parcel in) {
        id          = in.readInt();
        namaUser    = in.readString();
        kategori    = in.readString();
        keterangan  = in.readString();
        alamat      = in.readString();
        latitude    = in.readDouble();
        longitude   = in.readDouble();
        fotoPath    = in.readString();
        waktu       = in.readLong();
    }

    public static final Creator<laporan> CREATOR = new Creator<laporan>() {
        @Override
        public laporan createFromParcel(Parcel in) { return new laporan(in); }
        @Override
        public laporan[] newArray(int size)        { return new laporan[size]; }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(namaUser);
        dest.writeString(kategori);
        dest.writeString(keterangan);
        dest.writeString(alamat);
        dest.writeDouble(latitude);
        dest.writeDouble(longitude);
        dest.writeString(fotoPath);
        dest.writeLong(waktu);
    }

    @Override
    public int describeContents() { return 0; }

    // ── Getter & Setter ────────────────────────────────
    public int getId()                  { return id; }
    public void setId(int id)           { this.id = id; }
    public String getNamaUser()         { return namaUser; }
    public void setNamaUser(String v)   { this.namaUser = v; }
    public String getKategori()         { return kategori; }
    public void setKategori(String v)   { this.kategori = v; }
    public String getKeterangan()       { return keterangan; }
    public void setKeterangan(String v) { this.keterangan = v; }
    public String getAlamat()           { return alamat; }
    public void setAlamat(String v)     { this.alamat = v; }
    public double getLatitude()         { return latitude; }
    public void setLatitude(double v)   { this.latitude = v; }
    public double getLongitude()        { return longitude; }
    public void setLongitude(double v)  { this.longitude = v; }
    public String getFotoPath()         { return fotoPath; }
    public void setFotoPath(String v)   { this.fotoPath = v; }
    public long getWaktu()              { return waktu; }
    public void setWaktu(long v)        { this.waktu = v; }
}
