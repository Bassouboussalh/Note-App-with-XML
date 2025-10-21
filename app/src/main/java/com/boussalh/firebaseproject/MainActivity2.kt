package com.boussalh.firebaseproject

import android.content.ClipData.Item
import android.content.DialogInterface
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.boussalh.firebaseproject.databinding.ActivityMain2Binding
import com.boussalh.firebaseproject.databinding.ActivityMainBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity2 : AppCompatActivity() {

    lateinit var mainBinding: ActivityMain2Binding
    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val myReference: DatabaseReference = database.reference.child("usersNote")

    val userList = ArrayList<Users>()
    lateinit var usersAdapter: UserAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mainBinding = ActivityMain2Binding.inflate(layoutInflater)
        val view = mainBinding.root
        setContentView(view)

        mainBinding.floatingActionButton.setOnClickListener {
            intent = Intent(this@MainActivity2, AddUserActivity::class.java)
            startActivity(intent)
        }
        mainBinding.deleteIcon.setOnClickListener {
            showDialogMessage()
        }
        ItemTouchHelper(object :
            ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                TODO("Not yet implemented")
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val id = usersAdapter.getUserId(viewHolder.adapterPosition)
                myReference.child(id).removeValue()
                Toast.makeText(applicationContext, "The user was deleted", Toast.LENGTH_SHORT)
                    .show()
            }

        }).attachToRecyclerView(mainBinding.recyclerView)
        retrieveDataFromDatabase()

        val toggle = ActionBarDrawerToggle(
            this@MainActivity2, mainBinding.drawer, mainBinding.toolbar,
            R.string.open_navigation_drawer, R.string.close_navigation_drawer
        )
        mainBinding.drawer.addDrawerListener(toggle)
        toggle.syncState()
    }


    fun retrieveDataFromDatabase() {
        myReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                userList.clear()
                for (eachUser in snapshot.children) {
                    val user = eachUser.getValue(Users::class.java)
                    if (user != null) {
                        println("UserId : ${user.userId}")
                        println("UserName : ${user.userName}")
                        println("UserAge : ${user.userAge}")
                        println("UserNote : ${user.userNote}")
                        println("**************************")

                        userList.add(user)
                    }
                    usersAdapter = UserAdapter(this@MainActivity2, userList)
                    mainBinding.recyclerView.layoutManager = LinearLayoutManager(this@MainActivity2)
                    mainBinding.recyclerView.adapter = usersAdapter
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }
    fun showDialogMessage(){
        val dialogMessage = AlertDialog.Builder(this)
        dialogMessage.setTitle("Delete All Users")
        dialogMessage.setMessage("if click Yes, All users will be deleted," + "If you want to delete a specific, you can swip the item you want right or lift")
        dialogMessage.setNegativeButton("Cancel", DialogInterface.OnClickListener { dialogInterface, i ->
            dialogInterface.cancel()
        })
        dialogMessage.setPositiveButton("Yes", DialogInterface.OnClickListener { dialogInterface, i ->
            myReference.removeValue().addOnCompleteListener { task ->
                if(task.isSuccessful){
                    usersAdapter.notifyDataSetChanged()
                    Toast.makeText(applicationContext,"All users were deleted",Toast.LENGTH_SHORT).show()
                }
            }
        })
        dialogMessage.create().show()
    }


    override fun onBackPressed() {
        if (mainBinding.drawer.isDrawerOpen(GravityCompat.START)) {
            mainBinding.drawer.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}