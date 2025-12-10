// app/src/main/java/cornejo/adan/practica6_popcornfactory/PurchaseStore.kt
package cornejo.adan.practica6_popcornfactory

object PurchaseStore {
    private val purchases: MutableMap<Int, MutableList<String>> = mutableMapOf()

    fun add(moviePos: Int, seat: String) {
        if (moviePos < 0 || seat.isBlank()) return
        val list = purchases.getOrPut(moviePos) { mutableListOf() }
        if (!list.contains(seat)) list.add(seat) // Por qué: evita duplicados.
    }

    fun seatsFor(moviePos: Int): List<String> = purchases[moviePos]?.toList() ?: emptyList()

    fun summary(): String {
        if (purchases.isEmpty()) return "Sin compras aún"
        val sb = StringBuilder("Asientos comprados:\n")
        purchases.toSortedMap().forEach { (moviePos, seats) ->
            val seatsStr = seats.sorted().joinToString(", ")
            sb.append("Película #$moviePos: $seatsStr\n")
        }
        return sb.toString().trim()
    }

    fun clearAll() { purchases.clear() }
}
