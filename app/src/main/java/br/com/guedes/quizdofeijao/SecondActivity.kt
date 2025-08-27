package br.com.guedes.quizdofeijao

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textResposta = findViewById<TextView>(R.id.textResposta)
        val buttonFinish = findViewById<Button>(R.id.buttonFinish)

        val resposta = intent.getStringExtra("resposta")
        textResposta.text = resposta

        buttonFinish.setOnClickListener {
            finish()
        }

        Log.d("CICLO", "SecondActivity -> onCreate")
        Toast.makeText(this, "SecondActivity: onCreate", Toast.LENGTH_SHORT).show()
    }

    override fun onStart() {
        super.onStart()
        Log.d("CICLO", "SecondActivity -> onStart")
        Toast.makeText(this, "SecondActivity: onStart", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Log.d("CICLO", "SecondActivity -> onResume")
        Toast.makeText(this, "SecondActivity: onResume", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d("CICLO", "SecondActivity -> onPause")
        Toast.makeText(this, "SecondActivity: onPause", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Log.d("CICLO", "SecondActivity -> onStop")
        Toast.makeText(this, "SecondActivity: onStop", Toast.LENGTH_SHORT).show()
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("CICLO", "SecondActivity -> onRestart")
        Toast.makeText(this, "SecondActivity: onRestart", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CICLO", "SecondActivity -> onDestroy")
        Toast.makeText(this, "SecondActivity: onDestroy", Toast.LENGTH_SHORT).show()
    }
}
