class Solution {
    fun optimizeCache(capacity: Int, requests: IntArray): Int {
        if (capacity == 0) return requests.size

        val cache = object : LinkedHashMap<Int, Boolean>(
            capacity,
            0.75f,
            true
        ) {
            override fun removeEldestEntry(
                eldest: MutableMap.MutableEntry<Int, Boolean>
            ): Boolean {
                return size > capacity
            }
        }

        var misses = 0

        for (model in requests) {
            if (!cache.containsKey(model)) {
                misses++
            }
            cache[model] = true
        }

        return misses
    }
}
