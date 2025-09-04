package com.example.intentsdiscussion

import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentsdiscussion.databinding.ActivitySecondBinding
import com.example.intentsdiscussion.models.UserModel

class SecondActivity : AppCompatActivity() {
    private lateinit var binding : ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Receive the message
        val receivedMessage = intent.getStringExtra("user_message")
        if(receivedMessage != null){
           // binding.txtReceivedMessage.text = receivedMessage ?: "No message received"
            binding.txtReceivedMessage.text = receivedMessage
        }

        val type = intent.getStringExtra("dataType")

        val displayText = when (type) {
            "String" -> "Received String: ${intent.getStringExtra("dataValue")}"
            "Int" -> "Received Int: ${intent.getIntExtra("dataValue", 0)}"
            "Boolean" -> "Received Boolean: ${intent.getBooleanExtra("dataValue", false)}"
            "Double" -> "Received Double: ${intent.getDoubleExtra("dataValue", 0.0)}"
            "ArrayList" -> {
                val list = intent.getStringArrayListExtra("dataValue")
                "Received ArrayList: ${list?.joinToString(", ")}"
            }
            "Object" -> {
                val user = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    intent.getSerializableExtra("dataValue", UserModel::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getSerializableExtra("dataValue") as UserModel
                }
                "Received Object: ${user?.name}, Age: ${user?.age}"
            }
            else -> "No data received"
        }

        binding.txtReceivedMessage.text = displayText
    }
}