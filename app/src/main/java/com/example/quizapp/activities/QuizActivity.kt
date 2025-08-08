package com.example.quizapp.activities

import android.content.Intent
import android.os.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.quizapp.R
import com.example.quizapp.data.QuestionBank
import com.example.quizapp.utils.SoundUtils

class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var timerText: TextView
    private lateinit var feedbackText: TextView
    private lateinit var optionButtons: List<Button>

    private var questions = listOf<com.example.quizapp.data.Question>()
    private var currentIndex = 0
    private var correctCount = 0
    private var totalAttempted = 0
    private var streak = 0
    private var timer: CountDownTimer? = null

    private var timeLeftInMillis: Long = 15000L
    private var timerRunning = false
    private var questionStartTime: Long = 0L

    var cleverTapDefaultInstance: CleverTapAPI? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        cleverTapDefaultInstance = CleverTapAPI.getDefaultInstance(applicationContext)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        timerText = findViewById(R.id.timerText)
        feedbackText = findViewById(R.id.feedbackText)
        optionButtons = listOf(
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3),
            findViewById(R.id.option4)
        )

        val category = intent.getStringExtra("category")
        val difficulty = intent.getStringExtra("difficulty")

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt("currentIndex", 0)
            correctCount = savedInstanceState.getInt("correctCount", 0)
            totalAttempted = savedInstanceState.getInt("totalAttempted", 0)
            streak = savedInstanceState.getInt("streak", 0)
            timeLeftInMillis = savedInstanceState.getLong("timeLeft", 15000)
        }

        questions = QuestionBank.getQuestions(category, difficulty).shuffled()
        loadQuestion()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentIndex", currentIndex)
        outState.putInt("correctCount", correctCount)
        outState.putInt("totalAttempted", totalAttempted)
        outState.putInt("streak", streak)
        outState.putLong("timeLeft", timeLeftInMillis)
        timer?.cancel()
    }

    private fun loadQuestion() {
        if (currentIndex >= questions.size) {
            val intent = Intent(this, SummaryActivity::class.java)
            intent.putExtra("correct", correctCount)
            intent.putExtra("total", totalAttempted)
            intent.putExtra("streak", streak)
            startActivity(intent)
            finish()
            return
        }

        val q = questions[currentIndex]
        questionStartTime = System.currentTimeMillis()

        val question_shown = mapOf(
            "questionId" to q.id,
            "category" to q.category
        )
        cleverTapDefaultInstance?.pushEvent("question_shown", question_shown)

        questionText.text = q.questionText
        feedbackText.text = ""
        q.options.forEachIndexed { i, option ->
            optionButtons[i].text = option
            optionButtons[i].isEnabled = true
            optionButtons[i].setBackgroundColor(getColor(R.color.default_button))
        }

        startTimer()

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                onAnswerSelected(index == q.correctAnswerIndex, button)
            }
        }
    }

    private fun startTimer() {
        timer?.cancel()
        timerRunning = true

        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                timerText.text = "Time: ${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                timerRunning = false
                onAnswerSelected(false, Button(this@QuizActivity))
            }
        }.start()
    }

    private fun onAnswerSelected(isCorrect: Boolean, selectedButton: Button) {
        timer?.cancel()
        timerRunning = false
        totalAttempted++

        val q = questions[currentIndex]
        val selectedOptionText = selectedButton.text.toString()
        val answerTimestamp = System.currentTimeMillis()
        val timeTakenMillis = answerTimestamp - questionStartTime
        val timeTakenSeconds = timeTakenMillis / 1000.0
        val questionResult = if (isCorrect) "Right" else "Wrong"

        val question_answered = mapOf(
            "questionId" to q.id,
            "selectedOption" to selectedOptionText,
            "questionResult" to questionResult,
            "timeTaken" to timeTakenSeconds
        )
        cleverTapDefaultInstance?.pushEvent("question_anwered", question_answered)

        if (isCorrect) {
            correctCount++
            streak++
            feedbackText.text = "Correct!"
            feedbackText.setTextColor(getColor(R.color.green))
            SoundUtils.playCorrect(this)
            selectedButton.setBackgroundColor(getColor(R.color.green))
        } else {
            streak = 0
            feedbackText.text = "Wrong!"
            feedbackText.setTextColor(getColor(R.color.red))
            SoundUtils.playWrong(this)
            selectedButton.setBackgroundColor(getColor(R.color.red))
            optionButtons[q.correctAnswerIndex].setBackgroundColor(getColor(R.color.green))
        }

        optionButtons.forEach { it.isEnabled = false }

        Handler(Looper.getMainLooper()).postDelayed({
            optionButtons.forEach {
                it.setBackgroundColor(getColor(R.color.default_button))
                it.isEnabled = true
            }
            feedbackText.text = ""
            timeLeftInMillis = 15000L // Reset timer for next question

            if ((currentIndex + 1) % 5 == 0 && currentIndex + 1 < questions.size) {
                startBreakTimer()
            } else {
                currentIndex++
                loadQuestion()
            }
        }, 1500)
    }

    private fun startBreakTimer() {
        feedbackText.text = "Take a short break..."
        feedbackText.setTextColor(getColor(R.color.teal_700))
        timerText.text = "Next question in 10s"

        cleverTapDefaultInstance?.pushEvent("quiz_break")
        optionButtons.forEach { it.isEnabled = false }

        object : CountDownTimer(10000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timerText.text = "Next question in ${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                feedbackText.text = ""
                timerText.text = ""
                currentIndex++
                timeLeftInMillis = 15000L
                loadQuestion()
            }
        }.start()
    }

    override fun onPause() {
        super.onPause()
        timer?.cancel()
        timerRunning = false
    }

    override fun onResume() {
        super.onResume()
        if (!timerRunning && timeLeftInMillis > 0) {
            startTimer()
        }
    }
}
