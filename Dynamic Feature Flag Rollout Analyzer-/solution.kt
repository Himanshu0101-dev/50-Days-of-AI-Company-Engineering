class Solution {

    fun analyzeRollout(
        rolloutPercentage: Int,
        errorRate: Double,
        latency: Int,
        userSatisfaction: Double
    ): String {

        if (rolloutPercentage !in 0..100) {
            return "INVALID_ROLLOUT"
        }

        if (errorRate < 0.0 || errorRate > 100.0 ||
            latency < 0 ||
            userSatisfaction < 0.0 ||
            userSatisfaction > 100.0) {
            return "INVALID_METRICS"
        }

        // Critical production issues
        if (errorRate > 5.0 ||
            latency > 1000 ||
            userSatisfaction < 60.0) {
            return "ROLL_BACK"
        }

        // Moderate performance issues
        if (errorRate > 2.0 ||
            latency > 500 ||
            userSatisfaction < 80.0) {
            return "PAUSE"
        }

        // Rollout already completed
        if (rolloutPercentage == 100) {
            return "COMPLETED"
        }

        // Healthy rollout
        return "EXPAND"
    }
}
