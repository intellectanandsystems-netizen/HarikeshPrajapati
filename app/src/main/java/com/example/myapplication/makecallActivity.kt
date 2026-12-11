package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class makecallActivity : AppCompatActivity() {

    lateinit var phoneEdt: EditText
    lateinit var callBtn: Button

    private val CALL_PERMISSION_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_makecall)

        phoneEdt = findViewById(R.id.idEdtPhone)
        callBtn = findViewById(R.id.idBtnCall)

        callBtn.setOnClickListener {

            val phoneNumber = phoneEdt.text.toString().trim()

            if (phoneNumber.isEmpty()) {
                Toast.makeText(this, "Enter Phone Number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkPermission()) {
                makeCall()
            } else {
                requestPermission()
            }
        }
    }

    private fun checkPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CALL_PHONE
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            CALL_PERMISSION_CODE
        )
    }

    private fun makeCall() {

        val phoneNumber = phoneEdt.text.toString().trim()

        val intent = Intent(Intent.ACTION_CALL)
        intent.data = Uri.parse("tel:$phoneNumber")

        if (checkPermission()) {
            startActivity(intent)
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        )

        if (requestCode == CALL_PERMISSION_CODE) {

            if (grantResults.isNotEmpty() &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED
            ) {
                makeCall()
            } else {
                Toast.makeText(
                    this,
                    "Call Permission Denied",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}