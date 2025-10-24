package com.example.deleteitemfromrecyclerview

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentListActivity : AppCompatActivity() {
    lateinit var deleteBtn: Button
    lateinit var searchBtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        val recyclerView: RecyclerView



        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student_list)


        val listStudent = mutableListOf<Student>()
        listStudent.add(Student(id = 1, "Ahmed",22,"Male",false))
        listStudent.add(Student(id = 2, "Abdullah",21,"Male",false))
        listStudent.add(Student(id = 3, "Haseeb",26,"Male",false))
        listStudent.add(Student(id = 4, "Samim",24,"Male",false))
        listStudent.add(Student(id = 5, "Shahzaib",23,"Male",false))
        listStudent.add(Student(id = 6, "Mumtaz Qadri",21,"Male",false))
        listStudent.add(Student(id = 7, "Ubaid",25,"Male",false))
        listStudent.add(Student(id = 8, "Allah Ditta",27,"Male",false))
        recyclerView = findViewById<RecyclerView>(R.id.rvStudents)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = StudentAdapter(listStudent)
        recyclerView.adapter = adapter



        deleteBtn = findViewById<Button>(R.id.btnDelete)
        deleteBtn.setOnClickListener {

//            listStudent.removeAll {
//                student ->
//                student.isSelected
//            }
//            adapter.notifyDataSetChanged()
            val deletedStudent = mutableListOf<Student>()
            for(student in listStudent)
            {
                if(student.isSelected)
                {
//                    listStudent.remove(student)
                    deletedStudent.add(student)
                }
            }
            listStudent.removeAll(deletedStudent)
            adapter.notifyDataSetChanged()
            //Toast.makeText(this, listDeleted.toString(), Toast.LENGTH_SHORT).show()
        }


        searchBtn = findViewById<Button>(R.id.btnSearch)
        searchBtn.setOnClickListener {
            val find  = findViewById<EditText>(R.id.etSearch).text.toString()
            val findList = listStudent.filter {
                student ->
                student.name.contains(find)
            }
            val adapter = StudentAdapter(findList as MutableList<Student>)
            recyclerView.adapter = adapter
        }

    }
}