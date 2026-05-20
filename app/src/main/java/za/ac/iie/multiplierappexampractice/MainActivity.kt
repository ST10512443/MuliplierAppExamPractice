package za.ac.iie.multiplierappexampractice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //connecting components to variables
        val multiplNum1 = findViewById<EditText>(R.id.editNum1)
        val multiplNum2 = findViewById<EditText>(R.id.editNum2)
        val btnMultiply = findViewById<Button>(R.id.btnCalc)
        val txtAnswer = findViewById<TextView>(R.id.txtResult)


        btnMultiply.setOnClickListener {
            //must change from string to integer
            val num1 = multiplNum1.text.toString().toInt()
            val num2 = multiplNum2.text.toString().toInt()

            val answer = multiplyNumbers(num1, num2)
            txtAnswer.text = "Answer: $answer"

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    //function
    fun multiplyNumbers(number1: Int, number2: Int): Int {
        return number1 * number2
    }
}
