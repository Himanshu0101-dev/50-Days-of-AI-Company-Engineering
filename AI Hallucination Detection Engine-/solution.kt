import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)

    val n = scanner.nextInt()
    val m = scanner.nextInt()
    scanner.nextLine()

    val facts = HashSet<String>()

    repeat(n) {
        facts.add(scanner.nextLine().trim())
    }

    var hallucinations = 0

    repeat(m) {
        val statement = scanner.nextLine().trim()

        if (!facts.contains(statement)) {
            hallucinations++
        }
    }

    println(hallucinations)
}
