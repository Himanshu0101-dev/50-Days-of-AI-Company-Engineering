data class AccuracyRecord(
    val date: String,
    val accuracy: Double
)

fun detectModelDrift(records: List<AccuracyRecord>): List<String> {
    val driftDays = mutableListOf<String>()

    for (record in records) {
        if (record.accuracy < 0.80) {
            driftDays.add(record.date)
        }
    }

    return driftDays
}

fun main() {
    val records = listOf(
        AccuracyRecord("2026-11-01", 0.91),
        AccuracyRecord("2026-11-02", 0.89),
        AccuracyRecord("2026-11-03", 0.87),
        AccuracyRecord("2026-11-04", 0.75),
        AccuracyRecord("2026-11-05", 0.72),
        AccuracyRecord("2026-11-06", 0.90)
    )

    println(detectModelDrift(records))
}
