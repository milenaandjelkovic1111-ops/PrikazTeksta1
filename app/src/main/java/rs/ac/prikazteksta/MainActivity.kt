package rs.ac.prikazteksta

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Povezivanje XML komponenti sa Kotlin kodom preko ID-jeva
        val etOptionNumber = findViewById<EditText>(R.id.etOptionNumber)
        val btnShowText = findViewById<Button>(R.id.btnShowText)
        val tvScrollableContent = findViewById<TextView>(R.id.tvScrollableContent)

        // Akcija koja se pokreće kada korisnik klikne na dugme
        btnShowText.setOnClickListener {
            // Uzimamo tekst iz polja za unos, brišemo razmake i pretvaramo u String
            val unetiTekst = etOptionNumber.text.toString().trim()

            // Provera unete opcije i prikazivanje odgovarajućeg teksta
            when (unetiTekst) {
                "1" -> tvScrollableContent.text = getString(R.string.text1)
                "2" -> tvScrollableContent.text = getString(R.string.text2)
                "3" -> tvScrollableContent.text = getString(R.string.text3)
                "" -> {
                    Toast.makeText(this, "Molimo unesite broj opcije!", Toast.LENGTH_SHORT).show()
                    tvScrollableContent.text = ""
                }
                else -> {
                    Toast.makeText(this, "Nepostojeća opcija! Unesite 1, 2 ili 3.", Toast.LENGTH_SHORT).show()
                    tvScrollableContent.text = ""
                }
            }
        }
    }
}