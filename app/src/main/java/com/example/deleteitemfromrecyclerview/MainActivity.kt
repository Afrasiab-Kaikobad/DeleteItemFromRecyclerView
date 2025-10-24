package com.example.deleteitemfromrecyclerview

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.edit
import com.example.deleteitemfromrecyclerview.databinding.ActivityMainBinding
import kotlinx.coroutines.sync.Mutex

object SharedResourced{
    val students: MutableList<Student> = mutableListOf()
}
class MainActivity : AppCompatActivity() {

    lateinit var bind: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityMainBinding.inflate(LayoutInflater.from(this))
        setContentView(bind.root)



//        val sharedPref = getSharedPreferences("MyPref", MODE_PRIVATE)
////        sharedPref.edit {
////
////            putString("username", "Afrasiab")
////            putInt("age", 25)
////            putBoolean("loggedIn", true)
////
////        } // or editor.commit()
//        sharedPref.edit {
//            putInt("age",40)
//        }
//
////        val sharedPref = getSharedPreferences("MyPref", MODE_PRIVATE)
//
//        val username = sharedPref.getString("username", "Guest")
//        val age = sharedPref.getInt("age", 0)
//        val isLoggedIn = sharedPref.getBoolean("loggedIn", false)
//
//        Toast.makeText(this, "Welcome $username, age: $age", Toast.LENGTH_SHORT).show()


    }

    fun clickAdd(view: View) {
        val id = bind.etStudentId.text.toString().toInt()
        val name = bind.etStudentName.text.toString()
        val age=bind.etStudentAge.text.toString().toInt()
        val student = Student(id = id, name = name, age = age, gender = if(bind.rbMale.isChecked) "Male" else "Female" )
        SharedResourced.students.add(student)
        val sharedPref = getSharedPreferences("student_data",MODE_PRIVATE)
        Toast.makeText(this, SharedResourced.students.toString(), Toast.LENGTH_SHORT).show()
    }

    fun clickNext(view: View){
        val intent = Intent(this, StudentListActivity::class.java)
        startActivity(intent)
    }
}