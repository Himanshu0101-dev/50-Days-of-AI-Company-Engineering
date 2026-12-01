def find_invalid_users(users):
    invalid_users = []

    for user_id, views, purchases in users:
        if views <= 0 or purchases < 0:
            invalid_users.append(user_id)

    return invalid_users


users = [
    ("U101", 25, 3),
    ("U102", 0, 1),
    ("U103", 14, 2),
    ("U104", -5, 0),
    ("U105", 20, -1)
]

print(find_invalid_users(users))
