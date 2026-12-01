# Real Company Scenario
You are a Data Engineer at an e-commerce company.
The AI recommendation system uses users' product-view history to suggest products. Recently, recommendations became poor because some users' activity data was missing due to a pipeline bug.
Your task is to identify users whose records are incomplete.
A user record is considered invalid if:
views <= 0
OR purchases < 0
Return all invalid user IDs.
# input 
users = [
    ("U101", 25, 3),
    ("U102", 0, 1),
    ("U103", 14, 2),
    ("U104", -5, 0),
    ("U105", 20, -1)
]
where:
(user_id, views, purchases)
# output 
["U102", "U104", "U105"]

# constraints 
1 ≤ N ≤ 100000
0 ≤ purchases ≤ 10000
-1000 ≤ views ≤ 100000
