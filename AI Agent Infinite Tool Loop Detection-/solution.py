def detect_agent_loop(logs):

    n = len(logs)

    for size in [2, 3]:

        for i in range(n - size * 3 + 1):

            pattern = logs[i:i + size]

            if (
                logs[i + size:i + 2 * size] == pattern and
                logs[i + 2 * size:i + 3 * size] == pattern
            ):
                return True

    return False


logs = [
    "SearchWeb",
    "ReadFile",
    "SearchWeb",
    "ReadFile",
    "SearchWeb",
    "ReadFile"
]

print(detect_agent_loop(logs))
