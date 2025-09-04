package com.example.intentsdiscussion

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentsdiscussion.databinding.ActivityMainBinding
import com.example.intentsdiscussion.models.UserModel
import kotlin.math.PI
import androidx.core.net.toUri
import com.example.intentsdiscussion.helpers.SharedPrefHelper

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding : ActivityMainBinding
    private lateinit var sharedPrefHelper: SharedPrefHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnExplicit.setOnClickListener(this)
        binding.btnSendString.setOnClickListener(this)
        binding.btnSendInt.setOnClickListener(this)
        binding.btnSendBoolean.setOnClickListener(this)
        binding.btnSendDouble.setOnClickListener(this)
        binding.btnSendList.setOnClickListener(this)
        binding.btnSendObject.setOnClickListener(this)
        binding.btnWeb.setOnClickListener(this)
        binding.btnDial.setOnClickListener(this)
        binding.btnSms.setOnClickListener(this)
        binding.btnEmail.setOnClickListener(this)
        binding.btnCamera.setOnClickListener(this)
        binding.btnGallery.setOnClickListener(this)
        binding.btnShare.setOnClickListener(this)
        binding.btnSave.setOnClickListener(this)
        binding.btnShare.setOnClickListener(this)

        sharedPrefHelper = SharedPrefHelper(this)

        // Load saved data when app opens
        val savedData = sharedPrefHelper.getData()
        if (savedData != null) {
            binding.edtMessage.setText("Saved data: $savedData")
        }
    }

    override fun onClick(p0: View?) {
        when(p0!!.id){
            binding.btnExplicit.id -> {
                val message = binding.edtMessage.text.toString()
                if (message.isNotEmpty()) {
                    Toast.makeText(this, "Sending data to Second Activity", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, SecondActivity::class.java)
                    intent.putExtra("user_message", message)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Please enter a message first", Toast.LENGTH_SHORT).show()
                }
            }
            binding.btnSendString.id -> {
                Toast.makeText(this, "Sending String...", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "String")
                intent.putExtra("dataValue", "Hello from MainActivity")
                startActivity(intent)
            }
            binding.btnSendInt.id -> {
                Toast.makeText(this, "Sending Int...", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "Int")
                intent.putExtra("dataValue", 123)
                startActivity(intent)
            }
            binding.btnSendBoolean.id -> {
                Toast.makeText(this, "Sending Boolean...", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "Boolean")
                intent.putExtra("dataValue", true)
                startActivity(intent)
            }
            binding.btnSendDouble.id -> {
                Toast.makeText(this, "Sending Double...", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "Double")
                intent.putExtra("dataValue", 3.14159)
                startActivity(intent)
            }
            binding.btnSendList.id -> {
                Toast.makeText(this, "Sending ArrayList...", Toast.LENGTH_SHORT).show()
                val list = arrayListOf("Apple", "Banana", "Cherry")
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "ArrayList")
                intent.putStringArrayListExtra("dataValue", list)
                startActivity(intent)
            }
            binding.btnSendObject.id -> {
                Toast.makeText(this, "Sending Object...", Toast.LENGTH_SHORT).show()
                val user = UserModel("Japhet", 25)
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("dataType", "Object")
                intent.putExtra("dataValue", user)
                startActivity(intent)
            }
            binding.btnWeb.id -> {
                Toast.makeText(this, "Opening Website (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_VIEW, "https://www.google.com".toUri())
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            binding.btnDial.id -> {
                Toast.makeText(this, "Dialing a Number (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_DIAL, "tel:123456789".toUri())
                startActivity(intent)
            }
            binding.btnSms.id -> {
                Toast.makeText(this, "Sending SMS (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_SENDTO, "smsto:123456789".toUri())
                intent.putExtra("sms_body", "Hello from Android App!")
                startActivity(intent)
            }
            binding.btnEmail.id -> {
                Toast.makeText(this, "Sending Email (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "message/rfc822"
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("test@example.com"))
                    putExtra(Intent.EXTRA_SUBJECT, "Greetings")
                    putExtra(Intent.EXTRA_TEXT, "This is a test email from Android app.")
                }
                startActivity(Intent.createChooser(intent, "Send Email"))
            }
            binding.btnCamera.id -> {
                Toast.makeText(this, "Opening Camera (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                startActivity(intent)
            }
            binding.btnGallery.id -> {
                Toast.makeText(this, "Opening Gallery (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                startActivity(intent)
            }
            // Share Text
            binding.btnShare.id -> {
                Toast.makeText(this, "Sharing Text (Implicit Intent)", Toast.LENGTH_SHORT).show()
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Check out this cool app!")
                }
                startActivity(Intent.createChooser(intent, "Share via"))
            }
            binding.btnSave.id ->{
                val name = binding.edtMessage.text.toString()
                if (name.isNotEmpty()) {
                    sharedPrefHelper.saveData(name)
                    binding.edtMessage.text.clear()
                    Toast.makeText(this,"Saved text $name", Toast.LENGTH_SHORT).show()
                }
            }
            binding.btnClear.id -> {
                sharedPrefHelper.clearData()
                Toast.makeText(this,"Save data has been cleared", Toast.LENGTH_SHORT).show()
            }
        }
    }
}