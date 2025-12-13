package com.example.a3105_daftarmahasiswa

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a3105_daftarmahasiswa.databinding.ActivityMainBinding
import com.example.a3105_daftarmahasiswa.db.AppDatabase
import com.example.a3105_daftarmahasiswa.db.Student
import com.example.a3105_daftarmahasiswa.ui.StudentAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter
    private var studentToUpdate: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = AppDatabase.getDatabase(this)
        setupRecyclerView()
        loadData()

        binding.btnSave.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val nim = binding.etNim.text.toString().trim()
            if (nama.isNotEmpty() && nim.isNotEmpty()) {
                if (studentToUpdate == null) {
                    // Mode Simpan (Insert)
                    val newStudent = Student(nama = nama, nim = nim)
                    saveStudent(newStudent)
                } else {
                    // Mode Update
                    val updatedStudent = studentToUpdate!!.copy(nama = nama, nim = nim)
                    updateStudent(updatedStudent)
                }
            } else {
                Toast.makeText(this, "Nama dan NIM tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun setupRecyclerView() {
        studentAdapter = StudentAdapter(
            mutableListOf(),
            onDelete = { student ->
                deleteStudent(student)
            },
            onClick = { student ->
                // Isi form untuk update
                studentToUpdate = student
                binding.etNama.setText(student.nama)
                binding.etNim.setText(student.nim)
                binding.btnSave.text = "Update"
            }
        )
        binding.rvStudents.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = studentAdapter
        }
    }
    private fun loadData() {
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }
    private fun saveStudent(student: Student) {
        lifecycleScope.launch {
            db.studentDao().insertStudent(student)
            resetForm()
            loadData()
            Toast.makeText(this@MainActivity, "Mahasiswa disimpan", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateStudent(student: Student) {
        lifecycleScope.launch {
            db.studentDao().updateStudent(student)
            resetForm()
            loadData()
            Toast.makeText(this@MainActivity, "Mahasiswa diperbarui", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteStudent(student: Student) {
        lifecycleScope.launch {
            db.studentDao().deleteStudent(student)
            loadData()
            Toast.makeText(this@MainActivity, "Mahasiswa dihapus", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetForm() {
        studentToUpdate = null
        binding.etNama.text.clear()
        binding.etNim.text.clear()
        binding.btnSave.text = "Simpan"
    }
}
