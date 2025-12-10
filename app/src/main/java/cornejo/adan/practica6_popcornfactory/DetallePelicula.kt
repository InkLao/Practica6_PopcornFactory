
package cornejo.adan.practica6_popcornfactory

import android.content.Intent
import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetallePelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_pelicula)

        var ns = 0
        var id = -1
        val detalle = intent.extras
        var title = ""

        if (detalle != null) {
            ns = detalle.getInt("numberSeats")
            title = detalle.getString("titulo")!!
            findViewById<TextView>(R.id.tv_nombre_pelicula).text = detalle.getString("titulo")
            findViewById<TextView>(R.id.tv_pelicula_desc).text = detalle.getString("sinopsis")
            findViewById<TextView>(R.id.tv_pelicula_desc).movementMethod = ScrollingMovementMethod()
            findViewById<ImageView>(R.id.iv_pelicula_imagen).setImageResource(detalle.getInt("header"))
            findViewById<TextView>(R.id.seatsLeft).text = "$ns seats available"
            id = detalle.getInt("pos")
        }
        val buyBtn = findViewById<Button>(R.id.buyTickets)
        if (ns == 0) {
            buyBtn.isEnabled = false
        } else {
            buyBtn.setOnClickListener {
                val intent = Intent(this, SeatSelection::class.java).apply {
                    putExtra("movie", id)
                    putExtra("name", title)
                }
                startActivity(intent)
            }
        }
    }
}
