def find_inventory_mismatches(warehouse, website):
    result = []

    for product in warehouse:
        if warehouse[product] != website.get(product, 0):
            result.append(
                (product,
                 warehouse[product],
                 website.get(product, 0))
            )

    return result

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

print(find_inventory_mismatches(warehouse, website))
