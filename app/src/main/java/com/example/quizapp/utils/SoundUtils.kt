package com.example.quizapp.utils
import android.content.Context
import android.media.MediaPlayer
import com.example.quizapp.R

object SoundUtils {
    fun playCorrect(context: Context) {
        MediaPlayer.create(context, R.raw.correct).start()
    }

    fun playWrong(context: Context) {
        MediaPlayer.create(context, R.raw.wrong).start()
    }
}
