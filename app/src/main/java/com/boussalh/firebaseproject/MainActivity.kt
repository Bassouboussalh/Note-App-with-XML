package com.boussalh.firebaseproject

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity : AppCompatActivity() {
    private lateinit var editTextName: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var loginButton: Button

    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val reference: DatabaseReference = database.reference.child("DataUsers")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.editTextName)
        editTextPassword = findViewById(R.id.editTextPassword)
        loginButton = findViewById(R.id.loginButton)

        loginButton.setOnClickListener {
            if (!editTextName.text.isEmpty() && !editTextPassword.text.isEmpty()) {
                intent = Intent(this@MainActivity,MainActivity2::class.java)
                startActivity(intent)
                val userName: String = editTextName.text.toString()
                val userPassword: String = editTextPassword.text.toString()
                reference.child("name").setValue(userName)
                reference.child("password").setValue(userPassword)
            }else{
                Toast.makeText(applicationContext,"name or password is empty", Toast.LENGTH_SHORT).show()
            }
        }
    }

}