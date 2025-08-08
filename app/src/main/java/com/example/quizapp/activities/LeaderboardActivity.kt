package com.example.quizapp.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.R

class LeaderboardActivity : AppCompatActivity() {
    private val mockData = listOf(
        "Alice - 10 Correct - Streak 5",
        "Bob - 9 Correct - Streak 3",
        "Charlie - 8 Correct - Streak 4"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)

        val leaderboardList = findViewById<ListView>(R.id.leaderboardList)
        leaderboardList.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mockData)
    }
}
