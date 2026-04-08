package natasya.putri.projectuts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import natasya.putri.projectuts.fragment.AdminBookingFragment

class AdminActivity:AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        supportFragmentManager.beginTransaction()
            .replace(R.id.frameAdmin, AdminBookingFragment())
            .commit()
    }
}