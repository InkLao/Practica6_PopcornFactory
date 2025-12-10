// app/src/main/java/cornejo/adan/practica6_popcornfactory/MainActivity.kt
package cornejo.adan.practica6_popcornfactory

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Debe ser el layout con @id/boton y @id/purchaseSummary

        // Mostrar toast con última compra si llega desde SeatSelection
        intent.getStringExtra("last_purchase")?.let { msg ->
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
        }

        // Mostrar resumen de compras (todas)
        val summary: TextView? = findViewById(R.id.purchaseSummary)
        summary?.text = PurchaseStore.summary()

        val button: Button? = findViewById(R.id.boton)
        button?.setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Mantener el resumen actualizado si vuelves más veces
        findViewById<TextView?>(R.id.purchaseSummary)?.text = PurchaseStore.summary()
    }
}
