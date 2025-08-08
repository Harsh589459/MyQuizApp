package com.example.quizapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.quizapp.R

class SummaryActivity : AppCompatActivity() {

    var cleverTapDefaultInstance: CleverTapAPI? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        val correct = intent.getIntExtra("correct", 0)
        val total = intent.getIntExtra("total", 0)
        val streak = intent.getIntExtra("streak", 0)

        val correctView = findViewById<TextView>(R.id.correctText)
        val totalView = findViewById<TextView>(R.id.totalText)
        val accuracyView = findViewById<TextView>(R.id.accuracyText)
        val streakView = findViewById<TextView>(R.id.streakText)

        cleverTapDefaultInstance = CleverTapAPI.getDefaultInstance(applicationContext)


        correctView.text = "Correct Answers: $correct"
        totalView.text = "Total Attempted: $total"
        accuracyView.text = "Accuracy: ${if (total == 0) 0 else (correct * 100 / total)}%"
        streakView.text = "Final Streak: $streak"

        val quiz_completed = mapOf(
            "totalScore" to correctView.text,
            "questionsAttempted" to totalView.text,
            "accuracy" to accuracyView.text,
        )
        cleverTapDefaultInstance?.pushEvent("quiz_completed", quiz_completed)

        findViewById<Button>(R.id.restartButton).setOnClickListener {
            val intent = Intent(this, LauncherActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        findViewById<Button>(R.id.exitButton).setOnClickListener {
            finishAffinity()
        }
    }
}