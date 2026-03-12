package com.example.recyclerview

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onCompleteClick: (Int) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTaskName: TextView = itemView.findViewById(R.id.tvTaskName)
        val tvTaskDescription: TextView = itemView.findViewById(R.id.tvTaskDescription)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnComplete: Button = itemView.findViewById(R.id.btnComplete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        val context = holder.itemView.context

        holder.tvTaskName.text = task.name
        holder.tvTaskDescription.text = task.description

        if (task.isCompleted) {
            holder.tvStatus.text = "✅ Concluída"
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.status_completed))
            holder.tvTaskName.paintFlags = holder.tvTaskName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.btnComplete.isEnabled = false
            holder.btnComplete.text = "Concluída"
            holder.btnComplete.alpha = 0.5f
            holder.itemView.alpha = 0.7f
        } else {
            holder.tvStatus.text = "⏳ Pendente"
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.status_pending))
            holder.tvTaskName.paintFlags = holder.tvTaskName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.btnComplete.isEnabled = true
            holder.btnComplete.text = "Marcar como Concluída"
            holder.btnComplete.alpha = 1.0f
            holder.itemView.alpha = 1.0f
        }

        holder.btnComplete.setOnClickListener {
            onCompleteClick(position)
        }
    }

    override fun getItemCount(): Int = tasks.size
}
