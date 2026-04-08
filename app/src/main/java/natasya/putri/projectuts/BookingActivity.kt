package natasya.putri.projectuts

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import natasya.putri.projectuts.DBOpenHelper
import java.util.*

class BookingActivity:AppCompatActivity(){

    lateinit var db: DBOpenHelper
    var selectedHarga=0
    var selectedDate=""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        db= DBOpenHelper(this)

        val spinnerKategori=findViewById<Spinner>(R.id.spinnerKategori)
        val spinnerDetail=findViewById<Spinner>(R.id.spinnerDetail)
        val txtHarga=findViewById<TextView>(R.id.txtHarga)

        val cursor=db.readableDatabase.rawQuery("SELECT * FROM kategori_paket",null)
        val list=ArrayList<String>()

        while(cursor.moveToNext()){
            list.add(cursor.getString(1))
        }

        spinnerKategori.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,list)

        spinnerKategori.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>, p1: android.view.View?, pos: Int, p3: Long) {

                val c=db.readableDatabase.rawQuery(
                    "SELECT * FROM detail_paket WHERE id_kategori=${pos+1}",null)

                val detailList=ArrayList<String>()

                while(c.moveToNext()){
                    val nama=c.getString(2)
                    val harga=c.getInt(3)
                    detailList.add("$nama - Rp$harga")
                }

                spinnerDetail.adapter=ArrayAdapter(this@BookingActivity,
                    android.R.layout.simple_spinner_dropdown_item,detailList)
            }

            override fun onNothingSelected(p0: AdapterView<*>) {}
        }

        spinnerDetail.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>, p1: android.view.View?, pos: Int, p3: Long) {

                val c=db.readableDatabase.rawQuery(
                    "SELECT harga FROM detail_paket WHERE id_kategori=${spinnerKategori.selectedItemPosition+1} LIMIT 1 OFFSET $pos",null)

                if(c.moveToFirst()){
                    selectedHarga=c.getInt(0)
                    txtHarga.text="Harga: Rp$selectedHarga"
                }
            }

            override fun onNothingSelected(p0: AdapterView<*>) {}
        }

        findViewById<Button>(R.id.btnTanggal).setOnClickListener {
            val cal=Calendar.getInstance()
            DatePickerDialog(this,{_,y,m,d->
                selectedDate="$d-${m+1}-$y"
            },cal.get(Calendar.YEAR),cal.get(Calendar.MONTH),cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        findViewById<Button>(R.id.btnBooking).setOnClickListener {

            val nama=findViewById<EditText>(R.id.edtNama).text.toString()
            val lokasi=findViewById<EditText>(R.id.edtLokasi).text.toString()
            val paket=spinnerKategori.selectedItem.toString()+" - "+spinnerDetail.selectedItem.toString()

            db.insertBooking(nama,paket,selectedHarga,selectedDate,lokasi)

            Toast.makeText(this,"Booking berhasil",Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}