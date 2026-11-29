orders = [
    ("ORD1", 500),
    ("ORD2", 700),
    ("ORD3", 300),
    ("ORD4", 900)
]

refunds_processed = [
    ("ORD1", 500),
    ("ORD2", 700),
    ("ORD4", 800)
]

# Convert to dictionaries for O(1) lookup
order_map = dict(orders)
refund_map = dict(refunds_processed)

# Find missing refunds
missing_refunds = []

for order_id in order_map:
    if order_id not in refund_map:
        missing_refunds.append(order_id)

# Find amount mismatches
mismatches = []

for order_id, refund_amount in refund_map.items():
    if order_id in order_map and refund_amount != order_map[order_id]:
        mismatches.append(
            (order_id, order_map[order_id], refund_amount)
        )

# Output results
print("Missing Refunds:")
for order_id in missing_refunds:
    print(order_id)

print("\nAmount Mismatch:")
for order_id, paid, refunded in mismatches:
    print(f"{order_id} -> Paid: {paid}, Refunded: {refunded}")
