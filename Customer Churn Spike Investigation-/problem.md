# Problem Statement
You work as a Data Analyst for a subscription-based platform.
Every day, the company records the number of users who cancel their subscriptions (churn). Normally, daily churn is around 50-100 users.
Management wants an automatic system to detect days with unusually high churn so the team can investigate potential issues such as:
Failed product release
Billing bugs
Mobile app crashes
Competitor promotions

A day is considered a churn spike if:
daily_churn > 2 × average_churn

Return all dates where a churn spike occurred.

# input 
[
("2026-11-01", 80),
("2026-11-02", 90),
("2026-11-03", 85),
("2026-11-04", 250),
("2026-11-05", 95),
("2026-11-06", 220)
]
# Output

[
"2026-11-04",
"2026-11-06"
]
