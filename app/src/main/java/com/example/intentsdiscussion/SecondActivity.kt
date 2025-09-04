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
    private lateinit var binding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //1. DETERMINE EXTRA STRING
        val receivedMessage = intent.getStringExtra("user_message")
        //2. IF STRING IS NOT NULL, SHOW IT TO THE USER
        if(receivedMessage != null){
            binding.txtMessage.text = receivedMessage
        }

        //1. GET THE DATA TYPE (PAYLOAD: data_type)
        val type = intent.getStringExtra("data_type")
        //2. DETERMINE DATA TYPE AND GET THE APPROPRIATE DATA (PAYLOAD: data_value)
        val displayText = when(type){
            "String" -> intent.getStringExtra("data_value")
            "Int" -> intent.getIntExtra("data_value",0).toString()
            "Boolean" -> intent.getBooleanExtra("data_value",false).toString()
            "Double" -> intent.getDoubleExtra("data_value",0.0).toString()
            "ArrayList" -> {
                val list = intent.getStringArrayExtra("data_value")
                list?.joinToString { ", " }
            }
            "Object" ->
            {
                val user = if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
                {
                    intent.getSerializableExtra("data_value", UserModel::class.java)
                }else{
                    @Suppress("DEPRECATION")
                    intent.getSerializableExtra("data_value") as UserModel
                }
                "Name: ${user?.name}, Age: ${user?.age}"
            }
            else -> "No data"
        }
        //3. DISPLAY TEXT TO USER IF NOT NULL OR SHOW "NO DATA RECEIVED"
        binding.txtMessage.text = displayText

    }
}