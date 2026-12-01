data class ChurnRecord(
    val date: String,
    val churnCount: Int
)

fun detectChurnSpikes(records: List<ChurnRecord>): List<String> {

    val average = records.map { it.churnCount }.average()

    val spikes = mutableListOf<String>()

    for (record in records) {
        if (record.churnCount > 2 * average) {
            spikes.add(record.date)
        }
    }

    return spikes
}

fun main() {

    val records = listOf(
        ChurnRecord("2026-11-01", 80),
        ChurnRecord("2026-11-02", 90),
        ChurnRecord("2026-11-03", 85),
        ChurnRecord("2026-11-04", 250),
        ChurnRecord("2026-11-05", 95),
        ChurnRecord("2026-11-06", 220)
    )

    println(detectChurnSpikes(records))
}
