class Solution {
    fun smartInterviewScheduler(start: IntArray, end: IntArray): Int {
        val interviews = start.indices.map { Pair(end[it], start[it]) }
            .sortedBy { it.first }

        var count = 0
        var lastEnd = -1

        for ((e, s) in interviews) {
            if (s >= lastEnd) {
                count++
                lastEnd = e
            }
        }

        return count
    }
}
