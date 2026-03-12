package com.example.recyclerview

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etTaskName: EditText
    private lateinit var etTaskDescription: EditText
    private lateinit var btnAddTask: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TaskAdapter

    private val taskList = mutableListOf<Task>()
    private var taskIdCounter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTaskName = findViewById(R.id.etTaskName)
        etTaskDescription = findViewById(R.id.etTaskDescription)
        btnAddTask = findViewById(R.id.btnAddTask)
        recyclerView = findViewById(R.id.recyclerView)

        adapter = TaskAdapter(taskList) { position ->
            taskList[position].isCompleted = true
            adapter.notifyItemChanged(position)
            Toast.makeText(this, "Tarefa \"${taskList[position].name}\" concluída!", Toast.LENGTH_SHORT).show()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAddTask.setOnClickListener {
            addTask()
        }
    }

    private fun addTask() {
        val name = etTaskName.text.toString().trim()
        val description = etTaskDescription.text.toString().trim()

        if (name.isEmpty()) {
            etTaskName.error = "Informe o nome da tarefa"
            etTaskName.requestFocus()
            return
        }

        if (description.isEmpty()) {
            etTaskDescription.error = "Informe a descrição da tarefa"
            etTaskDescription.requestFocus()
            return
        }

        val newTask = Task(
            id = taskIdCounter++,
            name = name,
            description = description
        )

        taskList.add(newTask)
        adapter.notifyItemInserted(taskList.size - 1)
        recyclerView.scrollToPosition(taskList.size - 1)

        etTaskName.text.clear()
        etTaskDescription.text.clear()
        etTaskName.requestFocus()

        Toast.makeText(this, "Tarefa \"$name\" adicionada!", Toast.LENGTH_SHORT).show()
    }
}
