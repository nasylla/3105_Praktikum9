package com.example.a3105_daftarmahasiswa.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.a3105_daftarmahasiswa.R
import com.example.a3105_daftarmahasiswa.db.Student

class StudentAdapter(
    private val list: MutableList<Student>,
    private val onDelete: (Student) -> Unit,
    private val onClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {
    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNama)
        val tvNim: TextView = view.findViewById(R.id.tvNim)
        val btnDelete: ImageView = view.findViewById(R.id.btnDelete)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return ViewHolder(view)
    }
    override fun getItemCount(): Int = list.size
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val student = list[position]
        holder.tvNama.text = student.nama
        holder.tvNim.text = student.nim

        holder.btnDelete.setOnClickListener {
            onDelete(student)
        }

        holder.itemView.setOnClickListener {
            onClick(student)
        }
    }
    fun setData(newList: List<Student>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }
}