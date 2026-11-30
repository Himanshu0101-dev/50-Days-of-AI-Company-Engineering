An e-commerce company has multiple warehouses. Sometimes inventory synchronization fails and the stock count becomes different across systems.

Your task is to find products whose stock differs between the Warehouse System and the Website System.
# input 
warehouse = {
    "P101": 50,
    "P102": 25,
    "P103": 40,
    "P104": 15
}

website = {
    "P101": 50,
    "P102": 20,
    "P103": 40,
    "P104": 10
}

# expected output 
[
    ("P102", 25, 20),
    ("P104", 15, 10)
]
