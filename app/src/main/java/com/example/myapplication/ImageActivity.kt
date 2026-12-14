package com.example.myapplication

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import java.io.File

class ImageActivity : AppCompatActivity() {

    private lateinit var imgPhoto: ImageView
    private lateinit var imageFile: File

    private val cameraLauncher =
        registerForActivityResult(
            ActivityResultContracts.TakePicture()
        ) { success ->

            if (success) {
                imgPhoto.setImageURI(Uri.fromFile(imageFile))

                Toast.makeText(
                    this,
                    "Image Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

            } else {
                Toast.makeText(
                    this,
                    "Image Capture Cancelled",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image)

        imgPhoto = findViewById(R.id.imgPhoto)
        val btnCapture = findViewById<Button>(R.id.btnCapture)

        val folder = File(filesDir, "images")

        if (!folder.exists()) {
            folder.mkdirs()
        }

        imageFile = File(folder, "captured.jpg")

        if (imageFile.exists() && imageFile.length() > 0) {
            imgPhoto.setImageURI(Uri.fromFile(imageFile))
        }

        btnCapture.setOnClickListener {

            imageFile = File(
                folder,
                "captured_${System.currentTimeMillis()}.jpg"
            )

            val imageUri = FileProvider.getUriForFile(
                this,
                "$packageName.provider",
                imageFile
            )

            cameraLauncher.launch(imageUri)
        }
    }
}
