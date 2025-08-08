package com.example.quizapp.activities
import java.text.SimpleDateFormat
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.quizapp.R
import java.util.Date
import java.util.Locale

class LauncherActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launcher)

        var cleverTapDefaultInstance: CleverTapAPI? = null
        cleverTapDefaultInstance = CleverTapAPI.getDefaultInstance(applicationContext)

        val categorySpinner = findViewById<Spinner>(R.id.spinnerCategory)
        val difficultySpinner = findViewById<Spinner>(R.id.spinnerDifficulty)
        val startQuizButton = findViewById<Button>(R.id.btnStartQuiz)

        val categories = listOf("Any", "Geography", "Math", "Science", "History")
        val difficulties = listOf("Any", "Easy", "Medium", "Hard")

        categorySpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        difficultySpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, difficulties)

        startQuizButton.setOnClickListener {
            val selectedCategory = categorySpinner.selectedItem.toString().takeIf { it != "Any" }
            val selectedDifficulty = difficultySpinner.selectedItem.toString().takeIf { it != "Any" }
            val currentTime = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())

            val prodViewedAction = mapOf(
                "category" to selectedCategory,
                "difficulty" to selectedDifficulty,
                "start_time" to currentTime
                )
            cleverTapDefaultInstance?.pushEvent("quiz_started", prodViewedAction)

            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("category", selectedCategory)
            intent.putExtra("difficulty", selectedDifficulty)
            startActivity(intent)
        }
    }
}