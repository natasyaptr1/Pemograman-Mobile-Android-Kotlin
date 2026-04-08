package natasya.putri.projectuts.fragment

import android.database.Cursor
import android.os.Bundle
import android.view.*
import android.widget.ListView
import android.widget.SimpleCursorAdapter
import androidx.fragment.app.Fragment
import natasya.putri.projectuts.R
import natasya.putri.projectuts.DBOpenHelper

class BookingFragment : Fragment() {

    lateinit var db: DBOpenHelper

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val v = inflater.inflate(R.layout.fragment_booking, container, false)

        val list = v.findViewById<ListView>(R.id.listView)
        db = DBOpenHelper(requireContext())

        val cursor: Cursor = db.getBooking()

        val adapter = SimpleCursorAdapter(
            context,
            android.R.layout.simple_list_item_2,
            cursor,
            arrayOf("paket", "status"),
            intArrayOf(android.R.id.text1, android.R.id.text2),
            0
        )

        list.adapter = adapter

        return v
    }
}