A company releases new features using feature flags. Each user action log contains:

(user_id, feature_flag, status)
status = ON → feature enabled
status = OFF → feature disabled

A rollout bug occurs when a user receives conflicting states for the same feature within a short period.
Given logs, find all (user_id, feature_flag) pairs that have both ON and OFF states.
# example 
logs = [
    (101, "DarkMode", "ON"),
    (102, "DarkMode", "ON"),
    (101, "DarkMode", "OFF"),
    (103, "ChatAI", "ON"),
    (103, "ChatAI", "ON"),
    (104, "ChatAI", "OFF"),
]
# output 
[(101, "DarkMode")]

Because user 101 received both ON and OFF for DarkMode.
