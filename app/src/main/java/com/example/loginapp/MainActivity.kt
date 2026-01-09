package com.example.loginapp


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var usernameInput : EditText
    lateinit var passwordInput : EditText
    lateinit var loginBtn : Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        findViews()
        handleLogin()
//        usernameInput = findViewById(R.id.username_input)
//        passwordInput = findViewById(R.id.password_input)
//        loginBtn = findViewById(R.id.login_btn)
//
//        loginBtn.setOnClickListener{
//            val username = usernameInput.text.toString()
//            val passowrd = passwordInput.text.toString()
//            Log.i("Test Credentials", "Username: $username and Password : $passowrd")
    }
    private fun handleLogin() {
        loginBtn.setOnClickListener {
            val uname = "admin"
            val password = "admin"

            if (
                uname == usernameInput.text.toString() &&
                password == passwordInput.text.toString()
            ) {
                Toast.makeText(this, "Login Done", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Login Not Done", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun findViews() {
        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.login_btn)
    }
}

