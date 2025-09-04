package com.example.intentsdiscussion

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentsdiscussion.databinding.ActivityMainBinding
import com.example.intentsdiscussion.models.UserModel

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnExplicit.setOnClickListener(this)
        binding.btnSendObject.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
        when(p0!!.id){
            binding.btnExplicit.id -> {
                Toast.makeText(this,"Explicit intent is called",Toast.LENGTH_SHORT).show()
                val message = binding.edtMessage.text.toString()
                val intent = Intent(this, SecondActivity::class.java)

                if(message.isNotEmpty()){
                    intent.putExtra("user_message",message)
                }

                startActivity(intent)
            }
            binding.btnSendObject.id -> {
                Toast.makeText(this,"Sending Object", Toast.LENGTH_SHORT).show()
                val user = UserModel("Japhet",32)
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("data_type","Object")
                intent.putExtra("data_value",user)

                startActivity(intent)
            }
        }
    }
}