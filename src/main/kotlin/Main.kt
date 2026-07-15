// Kotlin survey application (build variant 3)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Survey(val id: Int, val name: String, val category: String? = null)

fun main() {
    val items = mutableListOf<Survey>()
    items.add(Survey(1, "first"))

    val first: Survey? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
