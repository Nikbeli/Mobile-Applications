package englishmobile.com

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonWorkout : Button = findViewById(R.id.button_workout)

        val buttonTest : Button = findViewById(R.id.button_test)

        buttonWorkout.setOnClickListener {
            val intentWorkout = Intent(this, MainActivity::class.java)
            startActivity(intentWorkout)
        }

        buttonTest.setOnClickListener {
//            val intentTest = Intent(this, MainActivity::class.java)
//            startActivity(intentTest)
        }
    }
}