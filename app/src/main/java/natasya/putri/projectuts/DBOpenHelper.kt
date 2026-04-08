package natasya.putri.projectuts

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBOpenHelper(context: Context) :
    SQLiteOpenHelper(context, "mua.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE kategori_paket (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT
            )
        """)

        // TABEL DETAIL
        db.execSQL("""
            CREATE TABLE detail_paket (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                id_kategori INTEGER,
                nama TEXT,
                harga INTEGER
            )
        """)

        // TABEL BOOKING
        db.execSQL("""
            CREATE TABLE booking (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                paket TEXT,
                harga INTEGER,
                tanggal TEXT,
                lokasi TEXT,
                status TEXT
            )
        """)

        insertDummy(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Kosong saja untuk sekarang (UTS)
    }

    // 🔥 DATA AWAL BIAR APP TERLIHAT HIDUP
    private fun insertDummy(db: SQLiteDatabase) {

        db.execSQL("INSERT INTO kategori_paket VALUES (1,'Bundling')")
        db.execSQL("INSERT INTO kategori_paket VALUES (2,'Make Up')")
        db.execSQL("INSERT INTO kategori_paket VALUES (3,'Make Up & Attire')")
        db.execSQL("INSERT INTO kategori_paket VALUES (4,'Attire')")

        db.execSQL("INSERT INTO detail_paket VALUES (1,1,'Silver',50000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (2,1,'Gold',75000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (3,1,'Platinum',110000000)")

        db.execSQL("INSERT INTO detail_paket VALUES (4,2,'Wedding',3000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (5,2,'Tunangan',2000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (6,2,'Wisuda',1000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (7,2,'Karnaval',1500000)")
        db.execSQL("INSERT INTO detail_paket VALUES (8,2,'Year Book',1200000)")

        db.execSQL("INSERT INTO detail_paket VALUES (9,3,'Lamaran',4000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (10,3,'Karnaval',3500000)")
        db.execSQL("INSERT INTO detail_paket VALUES (11,3,'Year Book',3000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (12,3,'Wisuda',2800000)")
        db.execSQL("INSERT INTO detail_paket VALUES (13,3,'Wedding',7000000)")

        db.execSQL("INSERT INTO detail_paket VALUES (14,4,'Karnaval',1000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (15,4,'Tunangan',2000000)")
        db.execSQL("INSERT INTO detail_paket VALUES (16,4,'Year Book',1500000)")
        db.execSQL("INSERT INTO detail_paket VALUES (17,4,'Wisuda',1200000)")
    }

    // ✅ INSERT BOOKING
    fun insertBooking(
        nama: String,
        paket: String,
        harga: Int,
        tanggal: String,
        lokasi: String
    ) {
        val db = writableDatabase
        val cv = ContentValues()

        cv.put("nama", nama)
        cv.put("paket", paket)
        cv.put("harga", harga)
        cv.put("tanggal", tanggal)
        cv.put("lokasi", lokasi)
        cv.put("status", "Pending")

        db.insert("booking", null, cv)
    }

    fun getBooking(): Cursor {
        return readableDatabase.rawQuery("SELECT * FROM booking", null)
    }

    fun updateStatus(id: String) {
        val db = writableDatabase
        db.execSQL("UPDATE booking SET status='Sukses' WHERE id=$id")
    }
}