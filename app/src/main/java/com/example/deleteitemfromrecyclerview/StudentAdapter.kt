package com.example.deleteitemfromrecyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val students: MutableList<Student>,
    //private val onSelectionChanged: (Int) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cbSelect: CheckBox = itemView.findViewById(R.id.cbSelect)
        private val tvStudentId: TextView = itemView.findViewById(R.id.tvStudentId)
        private val tvStudentName: TextView = itemView.findViewById(R.id.tvStudentName)
        private val tvStudentAge: TextView = itemView.findViewById(R.id.tvStudentAge)
        private val tvStudentGender: TextView = itemView.findViewById(R.id.tvStudentGender)
        private val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        private val btnDeleteItem: Button = itemView.findViewById(R.id.btnDeleteItem)

        fun bind(student: Student) {
            tvStudentId.text = "ID: ${student.id}"
            tvStudentName.text = student.name
            tvStudentAge.text = "Age: ${student.age}"
            tvStudentGender.text = "Gender: ${student.gender}"
            cbSelect.isChecked = student.isSelected
            cbSelect.setOnCheckedChangeListener {
                a,state->
                student.isSelected = state
//                if(state)
//                    student.isSelected = true
//                else
//                    student.isSelected = false
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_item, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(students[position])
    }

    override fun getItemCount(): Int = students.size
}