package com.example.patientinformationapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val spinner = findViewById<Spinner>(R.id.spinnerIllness)
        val etDate = findViewById<EditText>(R.id.etDate)
        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnSMS = findViewById<Button>(R.id.btnSMS)
        val btnEmail = findViewById<Button>(R.id.btnEmail)

        // Spinner Data
        val illnesses = arrayOf("Fever", "Cold", "Headache", "Diabetes")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, illnesses)
        spinner.adapter = adapter

        // Call Doctor
        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:9876543210")
            startActivity(intent)
        }

        // Send SMS
        btnSMS.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("sms:9876543210")
            intent.putExtra("sms_body", "Appointment booked successfully")
            startActivity(intent)
        }

        // Send Email
        btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("doctor@gmail.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Patient Appointment")
            intent.putExtra(Intent.EXTRA_TEXT,
                "Name: ${etName.text}\nAge: ${etAge.text}\nDate: ${etDate.text}"
            )
            startActivity(Intent.createChooser(intent, "Send Email"))
        }
    }
}