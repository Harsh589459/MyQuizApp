package com.example.quizapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.clevertap.android.sdk.CleverTapAPI
import com.example.quizapp.R
import com.example.quizapp.data.User
import com.example.quizapp.utils.SessionManager
import java.util.Date

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var cleverTapDefaultInstance: CleverTapAPI? = null
        cleverTapDefaultInstance = CleverTapAPI.getDefaultInstance(applicationContext)
        setContentView(R.layout.activity_signup)

        val name = findViewById<EditText>(R.id.editName)
        val phone = findViewById<EditText>(R.id.editPhone)
        val email = findViewById<EditText>(R.id.editEmail)
        val password = findViewById<EditText>(R.id.editPassword)
        val identity = findViewById<EditText>(R.id.editIdentity)
        val signUpBtn = findViewById<Button>(R.id.btnSignup)
        val loginText = findViewById<TextView>(R.id.textLogin)
        loginText.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }


        signUpBtn.setOnClickListener {
            val user = User(name.text.toString(), phone.text.toString(), email.text.toString(), password.text.toString(), identity.text.toString())
            val prefs = getSharedPreferences("users", MODE_PRIVATE)
            prefs.edit().putString(user.email, "${user.name},${user.phone},${user.password},${user.identity}").apply()
            val profileUpdate = HashMap<String, Any>()
            profileUpdate["Name"] = user.name // String
            profileUpdate["Identity"] = user.identity // String or number
            profileUpdate["Email"] = user.email // Email address of the user
            profileUpdate["Phone"] = user.phone
            profileUpdate["password"] = user.password
            profileUpdate["DOB"] = Date() // Date of Birth. Set the Date object to the appropriate value first
            profileUpdate["MSG-push"] = true // Enable push notifications

            cleverTapDefaultInstance?.onUserLogin(profileUpdate)
            cleverTapDefaultInstance?.pushEvent("test_event")
            Toast.makeText(this, "Signup successful", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LauncherActivity::class.java))
            finish()

        }
    }
}

