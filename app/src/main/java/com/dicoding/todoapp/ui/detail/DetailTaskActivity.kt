package com.dicoding.todoapp.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dicoding.todoapp.R
import com.dicoding.todoapp.utils.DateConverter
import com.dicoding.todoapp.ui.ViewModelFactory
import com.dicoding.todoapp.utils.TASK_ID
import com.google.android.material.textfield.TextInputEditText

class DetailTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        //TODO 11 : Show detail task and implement delete action
        val taskId = intent.getIntExtra(TASK_ID, 0)
        val viewModel = ViewModelProvider(
            this,
            ViewModelFactory.getInstance(this)
        )[DetailTaskViewModel::class.java]

        viewModel.setTaskId(taskId)
        viewModel.task.observe(this) { task ->
            findViewById<TextInputEditText>(R.id.detail_ed_title).setText(task.title)
            findViewById<TextInputEditText>(R.id.detail_ed_description).setText(task.description)
            findViewById<TextInputEditText>(R.id.detail_ed_due_date)
                .setText(DateConverter.convertMillisToString(task.dueDateMillis))
        }

        findViewById<android.view.View>(R.id.btn_delete_task).setOnClickListener {
            viewModel.deleteTask {
                finish()
            }
        }

    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
