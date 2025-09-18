package com.example.lab_week_01
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import com.google.android.material.textfield.TextInputEditText
import android.widget.Toast
import android.view.Gravity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameSubmit = findViewById<Button>(R.id.name_submit)

        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentNumberInput = findViewById<TextInputEditText>(R.id.student_number_input)

        nameSubmit.setOnClickListener {
            val nameInput = findViewById<TextInputEditText>(R.id.name_input)?.text.toString().trim()
            val studentNumberText = studentNumberInput?.text.toString().trim()

            if(nameInput.isNotEmpty()){
                if (studentNumberText.length == 11) {
                    nameDisplay?.text = "${getString(R.string.name_greet)} $nameInput ($studentNumberText)"
                } else {
                    val toast = Toast.makeText(
                        this,
                        "Student number has to be 11 digits long",
                        Toast.LENGTH_LONG
                    )
                    toast.setGravity(Gravity.CENTER, 0, 0)
                    toast.show()
                }
            }
            else {
                val toast = Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_LONG)
                toast.setGravity(Gravity.CENTER, 0, 0)
                toast.show()
            }
        }
    }
}