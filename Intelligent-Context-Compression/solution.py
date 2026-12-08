class Solution:
    def intelligentContextCompression(self, n, K, tokens, importance):
        dp = [0] * (K + 1)

        for i in range(n):
            for j in range(K, tokens[i] - 1, -1):
                dp[j] = max(
                    dp[j],
                    dp[j - tokens[i]] + importance[i]
                )

        return dp[K]


# Example Usage
n = 5
K = 10
tokens = [2, 3, 4, 5, 6]
importance = [6, 8, 7, 10, 12]

obj = Solution()
print(obj.intelligentContextCompression(n, K, tokens, importance))
