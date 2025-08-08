package com.example.quizapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.quizapp.R
import com.example.quizapp.utils.SessionManager

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var cleverTapDefaultInstance: CleverTapAPI? = null
        cleverTapDefaultInstance = CleverTapAPI.getDefaultInstance(applicationContext)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.editEmail)
        val password = findViewById<EditText>(R.id.editPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val session = SessionManager(this)

        val signupText = findViewById<TextView>(R.id.textSignup)



        loginBtn.setOnClickListener {
            val prefs = getSharedPreferences("users", MODE_PRIVATE)
            val stored = prefs.getString(email.text.toString(), null)

            if (stored != null && stored.split(",")[2] == password.text.toString()) {
                session.saveUser(email.text.toString())
                val profileUpdate = HashMap<String, Any>()
                profileUpdate["Email"] = email.text.toString()// Email address of the user
                profileUpdate["password"] = password.text.toString()
                cleverTapDefaultInstance?.onUserLogin(profileUpdate)



                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LauncherActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
            }
        }

        signupText.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
            finish()
        }
    }
}

