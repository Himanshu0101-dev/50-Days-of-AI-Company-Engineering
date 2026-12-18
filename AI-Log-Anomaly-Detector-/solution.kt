data class LogEntry(
    val timestamp: String,
    val level: String,
    val message: String
)

data class Anomaly(
    val timestamp: String,
    val message: String,
    val severity: String,
    val reason: String
)

class AILogAnomalyDetector {

    fun detectAnomalies(logs: List<LogEntry>): List<Anomaly> {
        val anomalies = mutableListOf<Anomaly>()
        val errorCounts = mutableMapOf<String, Int>()

        for (log in logs) {
            val message = log.message.lowercase()
            val level = log.level.uppercase()

            var severity = ""
            var reason = ""

            when {
                level == "CRITICAL" -> {
                    severity = "CRITICAL"
                    reason = "Critical system event detected"
                }

                "database" in message &&
                ("failed" in message || "error" in message) -> {
                    severity = "HIGH"
                    reason = "Database connection failure"
                }

                "memory" in message &&
                ("exceeded" in message || "high" in message) -> {
                    severity = "CRITICAL"
                    reason = "Abnormal memory usage"
                }

                "login failed" in message ||
                "failed login" in message -> {
                    severity = "MEDIUM"
                    reason = "Failed login attempt"
                }

                "timeout" in message -> {
                    severity = "HIGH"
                    reason = "Server timeout detected"
                }

                level == "ERROR" -> {
                    severity = "MEDIUM"
                    reason = "Application error detected"
                }
            }

            if (level == "ERROR") {
                val count = errorCounts.getOrDefault(message, 0) + 1
                errorCounts[message] = count

                if (count >= 3) {
                    severity = "HIGH"
                    reason = "Repeated error detected ($count occurrences)"
                }
            }

            if (severity.isNotEmpty()) {
                anomalies.add(
                    Anomaly(
                        log.timestamp,
                        log.message,
                        severity,
                        reason
                    )
                )
            }
        }

        return anomalies
    }
}

fun main() {
    val logs = listOf(
        LogEntry(
            "2026-12-18 10:00:00",
            "INFO",
            "Server started"
        ),
        LogEntry(
            "2026-12-18 10:01:00",
            "INFO",
            "User login successful"
        ),
        LogEntry(
            "2026-12-18 10:02:00",
            "ERROR",
            "Database connection failed"
        ),
        LogEntry(
            "2026-12-18 10:03:00",
            "CRITICAL",
            "Memory usage exceeded 95%"
        ),
        LogEntry(
            "2026-12-18 10:04
