// app/src/main/java/cornejo/adan/practica6_popcornfactory/SeatSelection.kt
package cornejo.adan.practica6_popcornfactory

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SeatSelection : AppCompatActivity() {
    private var selectedSeat: String = ""
    private lateinit var movieName: String
    private var moviePos: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_selection)

        val title: TextView = findViewById(R.id.titleSeats)
        intent.extras?.let { b ->
            moviePos = b.getInt("movie", -1)
            movieName = b.getString("name") ?: ""
            title.text = movieName
        }

        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)

        // Deshabilitar asientos ya comprados para esta película

        fun disablePurchasedSeats(vararg rows: RadioGroup, purchased: Set<String>) {
            if (purchased.isEmpty()) return
            rows.forEach { group ->
                for (i in 0 until group.childCount) {
                    val rb = group.getChildAt(i) as? RadioButton ?: continue
                    if (rb.text.toString() in purchased) {
                        rb.isEnabled = false // evita doble compra
                    }
                }
            }
        }
        disablePurchasedSeats(row1, row2, row3, row4, purchased = PurchaseStore.seatsFor(moviePos).toSet())

        val seatSelectionListener = RadioGroup.OnCheckedChangeListener { group, checkedId ->
            if (checkedId > -1) {
                val radioButton = findViewById<RadioButton>(checkedId)
                selectedSeat = radioButton.text.toString()
                when (group.id) {
                    R.id.row1 -> { row2.clearCheck(); row3.clearCheck(); row4.clearCheck() }
                    R.id.row2 -> { row1.clearCheck(); row3.clearCheck(); row4.clearCheck() }
                    R.id.row3 -> { row1.clearCheck(); row2.clearCheck(); row4.clearCheck() }
                    R.id.row4 -> { row1.clearCheck(); row2.clearCheck(); row3.clearCheck() }
                }
            }
        }
        row1.setOnCheckedChangeListener(seatSelectionListener)
        row2.setOnCheckedChangeListener(seatSelectionListener)
        row3.setOnCheckedChangeListener(seatSelectionListener)
        row4.setOnCheckedChangeListener(seatSelectionListener)

        val confirm: Button? = findViewById(R.id.confirm)
        confirm?.setOnClickListener {
            if (selectedSeat.isBlank()) {
                Toast.makeText(this, "Selecciona un asiento", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            PurchaseStore.add(moviePos, selectedSeat)
            val message = "Compra confirmada: $movieName - asiento $selectedSeat"

            // Ir a Inicio limpiando la pila y llevando un mensaje
            val home = Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                putExtra("last_purchase", message)
            }
            startActivity(home)
            finishAffinity() // Por qué: garantiza volver al inicio sin volver atrás a selección.
        }
    }


    private fun disablePurchasedSeats(
        vararg rows: RadioGroup,
        purchased: Set<String>
    ) {
        if (purchased.isEmpty()) return
        rows.forEach { group ->
            for (i in 0 until group.childCount) {
                val rb = group.getChildAt(i) as? RadioButton ?: continue
                val seat = rb.text.toString()
                if (seat in purchased) {
                    rb.isChecked = false
                    rb.isEnabled = false
                }
            }
        }
    }

}
