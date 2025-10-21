package com.boussalh.firebaseproject

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.boussalh.firebaseproject.databinding.ActivityUpdateUserBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UpdateUserActivity : AppCompatActivity() {
    private lateinit var updateUserBinding: ActivityUpdateUserBinding
    val database : FirebaseDatabase = FirebaseDatabase.getInstance()
    val myReference : DatabaseReference = database.reference.child("usersNote")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        updateUserBinding = ActivityUpdateUserBinding.inflate(layoutInflater)
        val view = updateUserBinding.root
        setContentView(view)

        getAndSetData()

        updateUserBinding.updateButton.setOnClickListener {
            updateData()
        }

    }

    fun getAndSetData() {
        val name = intent.getStringExtra("name")
        val age = intent.getIntExtra("age", 0).toString()
        val note = intent.getStringExtra("note")

        updateUserBinding.editTextUpdateName.setText(name)
        updateUserBinding.editTextUpdateAge.setText(age)
        updateUserBinding.editTextUpdateNote.setText(note)
    }

    fun updateData(){
        val updatName = updateUserBinding.editTextUpdateName.text.toString()
        val updateAge = updateUserBinding.editTextUpdateAge.text.toString().toInt()
        val updateNote = updateUserBinding.editTextUpdateNote.text.toString()
        val userId = intent.getStringExtra("id").toString()

        val userMap = mutableMapOf<String, Any>()
        userMap["userId"] = userId
        userMap["userName"] = updatName
        userMap["userAge"] = updateAge
        userMap["userNote"] = updateNote

        myReference.child(userId).updateChildren(userMap).addOnCompleteListener { task->
            if (task.isSuccessful){
                Toast.makeText(applicationContext,"The user has been updated", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}