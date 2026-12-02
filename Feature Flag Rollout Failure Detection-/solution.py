from collections import defaultdict

def detect_rollout_failures(logs):
    states = defaultdict(set)

    for user_id, feature, status in logs:
        states[(user_id, feature)].add(status)

    result = []

    for key, status_set in states.items():
        if len(status_set) > 1:
            result.append(key)

    return result


# Example
logs = [
    (101, "DarkMode", "ON"),
    (102, "DarkMode", "ON"),
    (101, "DarkMode", "OFF"),
    (103, "ChatAI", "ON"),
    (103, "ChatAI", "ON"),
    (104, "ChatAI", "OFF"),
]

print(detect_rollout_failures(logs))
