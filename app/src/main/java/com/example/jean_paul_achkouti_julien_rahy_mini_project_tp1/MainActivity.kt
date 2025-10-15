package com.example.jean_paul_achkouti_julien_rahy_mini_project_tp1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val cardBorder: String by lazy {
        "========================="
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect views
        val nameInput = findViewById<EditText>(R.id.editTextName)
        val ageInput = findViewById<EditText>(R.id.editTextAge)
        val nicknameInput = findViewById<EditText>(R.id.editTextNickname)
        val submitButton = findViewById<Button>(R.id.buttonSubmit)
        val resultView = findViewById<TextView>(R.id.textViewResult)

        submitButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val age = ageInput.text.toString().trim()
            val nickname = nicknameInput.text.toString().trim()

            if (name.isEmpty() || age.isEmpty() || nickname.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = """
                $cardBorder
                Name: $name
                Age: $age
                Nickname: $nickname
                $cardBorder
            """.trimIndent()

            resultView.text = result
        }
    }
}