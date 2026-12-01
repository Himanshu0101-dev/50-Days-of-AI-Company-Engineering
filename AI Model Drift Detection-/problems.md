# Problem Statement
You are working as a Machine Learning Engineer at an e-commerce company. The recommendation model predicts whether customers are likely to purchase products.
The ML Ops team tracks the model's daily accuracy. Recently, sales have dropped, and the team suspects that the model is suffering from model drift.
A model is considered drifting if its accuracy falls below 80% (0.80).
Given a list containing the date and model accuracy for each day, identify all dates where model drift occurred.
# input 
[
    ("2026-11-01", 0.91),
    ("2026-11-02", 0.89),
    ("2026-11-03", 0.87),
    ("2026-11-04", 0.75),
    ("2026-11-05", 0.72),
    ("2026-11-06", 0.90)
]
# output 
[
2026-11-04,
2026-11-05
]
# Constraints
1 ≤ N ≤ 100000
0.0 ≤ accuracy ≤ 1.0
