package com.example.gramavasathi

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.util.Calendar

class FarmDetailActivity : AppCompatActivity() {

    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_farm_detail)

        val txtName = findViewById<TextView>(R.id.txtFarmName)
        val txtDesc = findViewById<TextView>(R.id.txtDescription)
        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val edtName = findViewById<EditText>(R.id.edtName)
        val btnBook = findViewById<Button>(R.id.btnBook)
        val btnView = findViewById<Button>(R.id.btnView)

        val dbRef = FirebaseDatabase.getInstance().getReference("Bookings")

        // Set default date to today
        val cal = Calendar.getInstance()
        selectedDate = "${cal.get(Calendar.DAY_OF_MONTH)}/${cal.get(Calendar.MONTH) + 1}/${cal.get(Calendar.YEAR)}"

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            selectedDate = "$dayOfMonth/${month + 1}/$year"
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, BookingListActivity::class.java))
        }

        val farmName = intent.getStringExtra("farmName")
        val farmDesc = intent.getStringExtra("farmDesc")
        txtName.text = farmName ?: "Farm Name"
        txtDesc.text = farmDesc ?: "Farm Description"

        btnBook.setOnClickListener {
            val userName = edtName.text.toString().trim()

            if (userName.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bookingId = dbRef.push().key
            if (bookingId != null) {
                val booking = Booking(bookingId, userName, selectedDate)
                dbRef.child(bookingId).setValue(booking)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Booking Confirmed for $selectedDate! ✅", Toast.LENGTH_LONG).show()
                        edtName.text.clear()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed to book: ${it.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }
    }
}