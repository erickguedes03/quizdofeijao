package br.com.guedes.quizdofeijao

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textPergunta = findViewById<TextView>(R.id.textPergunta)
        val buttonNext = findViewById<Button>(R.id.buttonNext)

        textPergunta.text = "O que o João fez quando plantou o feijão mágico?"

        buttonNext.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("resposta", "Ele subiu no pé de feijão para ver se tinha Wi-Fi lá em cima")
            startActivity(intent)
        }

        Log.d("CICLO", "MainActivity -> onCreate")
        Toast.makeText(this, "MainActivity: onCreate", Toast.LENGTH_SHORT).show()
    }

    override fun onStart() {
        super.onStart()
        Log.d("CICLO", "MainActivity -> onStart")
        Toast.makeText(this, "MainActivity: onStart", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Log.d("CICLO", "MainActivity -> onResume")
        Toast.makeText(this, "MainActivity: onResume", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d("CICLO", "MainActivity -> onPause")
        Toast.makeText(this, "MainActivity: onPause", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Log.d("CICLO", "MainActivity -> onStop")
        Toast.makeText(this, "MainActivity: onStop", Toast.LENGTH_SHORT).show()
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("CICLO", "MainActivity -> onRestart")
        Toast.makeText(this, "MainActivity: onRestart", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CICLO", "MainActivity -> onDestroy")
        Toast.makeText(this, "MainActivity: onDestroy", Toast.LENGTH_SHORT).show()
    }
}
